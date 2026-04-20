package com.utilitrack.project._1iam.US001_user_role_management.dto;
import jakarta.validation.constraints.*;
import lombok.Data;
@Data
public class CreateRoleRequest {
    @NotBlank(message = "Role name is required")
    @Size(min=2, max=50)
    @Pattern(
            regexp = "^[A-Z]+( [A-Z]+)*$",
            message = "Role name must contain only UPPERCASE letters with spaces between words"
    )
    private String name;
    @Size(max=255) private String description;
}
