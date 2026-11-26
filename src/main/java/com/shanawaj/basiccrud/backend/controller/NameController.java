package com.shanawaj.basiccrud.backend.controller;

import com.shanawaj.basiccrud.backend.dto.NameRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class NameController {

    @PostMapping("/name")
    public String receiveName(@RequestBody NameRequest request) {

        return "Hello " + request.name()
                + ", your data reached Spring Boot!";
    }
}