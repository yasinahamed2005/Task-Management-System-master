package taskmanagementsystem.security;

public class AuthResponse {
    private Long id;
    private String username;
    private String role;

    // Constructor
    public AuthResponse(Long id, String username, String role) {
        this.id = id;
        this.username = username;
        this.role = role;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}
