package defpackage;
public abstract class gkg {
    public static final tc4 a;
    public static final tc4[] b;

    static {
        tc4 tc4Var = new tc4("auth_api_credentials_begin_sign_in", 9L);
        tc4 tc4Var2 = new tc4("auth_api_credentials_sign_out", 2L);
        a = tc4Var2;
        b = new tc4[]{tc4Var, tc4Var2, new tc4("auth_api_credentials_authorize", 1L), new tc4("auth_api_credentials_revoke_access", 1L), new tc4("auth_api_credentials_save_password", 4L), new tc4("auth_api_credentials_get_sign_in_intent", 6L), new tc4("auth_api_credentials_save_account_linking_token", 3L), new tc4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
