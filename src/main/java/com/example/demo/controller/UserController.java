package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.UserService;
import com.example.demo.model.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@CrossOrigin(origins = "*")
public class UserController {
    public final UserService service;
    public UserController(UserService service)
    {
        this.service=service;

    }
@PostMapping("/register")
public User register(@RequestBody UserRegisterRequest request)
{
  return service.createUser(request.getFullName(),request.getUsername(),request.getPassword());
}
}
@NoArgsConstructor
@AllArgsConstructor
@Data
class UserRegisterRequest
{
    private String fullName;
    private String username;
    private String password;
}

