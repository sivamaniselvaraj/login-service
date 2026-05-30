package org.assignments.loginservice.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginService implements UserDetailsService {

    //private final UserRepository repo;
    private final Map<String, UserDetails> users = new HashMap<>();

//    public MyUserDetailsService(UserRepository repo) {
//        this.repo = repo;
//    }
    public LoginService(PasswordEncoder passwordEncoder) {
        // Seed users. Passwords are stored encoded, never in plain text.
        users.put("admin", User.withUsername("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("ADMIN", "USER")   // becomes ROLE_ADMIN, ROLE_USER
                .build());

        users.put("user", User.withUsername("user")
                .password(passwordEncoder.encode("user123"))
                .roles("USER")
                .build());
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
//        MyUser u = repo.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException(username));
//        return User.withUsername(u.getUsername())
//                .password(u.getPasswordHash())              // already BCrypt-encoded
//                .authorities(u.getRoles().stream()
//                        .map(r -> "ROLE_" + r)              // ROLE_ prefix matters for hasRole()
//                        .toArray(String[]::new))
//                .build();

        UserDetails user = users.get(username);
        if (user == null) {
            throw new UsernameNotFoundException("No user found with username: " + username);
        }
        return user;
    }
}