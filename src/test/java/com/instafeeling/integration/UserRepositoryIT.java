package com.instafeeling.integration;

import com.instafeeling.domain.ports.storage.UserRepository;
import com.instafeeling.persistence.entities.UserEntity;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class UserRepositoryIT {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveUser() {
        Long savedId = userRepository.createAccount("test@email.com", "mypassword");
        assertNotNull(savedId);
    }
}