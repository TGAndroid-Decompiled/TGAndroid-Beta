package defpackage;
public abstract class aud {
    public static final yb4 a;
    public static final yb4[] b;

    static {
        yb4 yb4Var = new yb4("auth_api_credentials_begin_sign_in", 9L);
        yb4 yb4Var2 = new yb4("auth_api_credentials_sign_out", 2L);
        a = yb4Var2;
        b = new yb4[]{yb4Var, yb4Var2, new yb4("auth_api_credentials_authorize", 1L), new yb4("auth_api_credentials_revoke_access", 1L), new yb4("auth_api_credentials_save_password", 4L), new yb4("auth_api_credentials_get_sign_in_intent", 6L), new yb4("auth_api_credentials_save_account_linking_token", 3L), new yb4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
