package defpackage;
public abstract class opd {
    public static final bb4 a;
    public static final bb4[] b;

    static {
        bb4 bb4Var = new bb4("auth_api_credentials_begin_sign_in", 9L);
        bb4 bb4Var2 = new bb4("auth_api_credentials_sign_out", 2L);
        a = bb4Var2;
        b = new bb4[]{bb4Var, bb4Var2, new bb4("auth_api_credentials_authorize", 1L), new bb4("auth_api_credentials_revoke_access", 1L), new bb4("auth_api_credentials_save_password", 4L), new bb4("auth_api_credentials_get_sign_in_intent", 6L), new bb4("auth_api_credentials_save_account_linking_token", 3L), new bb4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
