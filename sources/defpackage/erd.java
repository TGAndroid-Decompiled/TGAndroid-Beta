package defpackage;
public abstract class erd {
    public static final ab4 a;
    public static final ab4[] b;

    static {
        ab4 ab4Var = new ab4("auth_api_credentials_begin_sign_in", 9L);
        ab4 ab4Var2 = new ab4("auth_api_credentials_sign_out", 2L);
        a = ab4Var2;
        b = new ab4[]{ab4Var, ab4Var2, new ab4("auth_api_credentials_authorize", 1L), new ab4("auth_api_credentials_revoke_access", 1L), new ab4("auth_api_credentials_save_password", 4L), new ab4("auth_api_credentials_get_sign_in_intent", 6L), new ab4("auth_api_credentials_save_account_linking_token", 3L), new ab4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
