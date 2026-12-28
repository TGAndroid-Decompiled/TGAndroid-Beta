package defpackage;
public abstract class ngg {
    public static final sc4 a;
    public static final sc4[] b;

    static {
        sc4 sc4Var = new sc4("auth_api_credentials_begin_sign_in", 9L);
        sc4 sc4Var2 = new sc4("auth_api_credentials_sign_out", 2L);
        a = sc4Var2;
        b = new sc4[]{sc4Var, sc4Var2, new sc4("auth_api_credentials_authorize", 1L), new sc4("auth_api_credentials_revoke_access", 1L), new sc4("auth_api_credentials_save_password", 4L), new sc4("auth_api_credentials_get_sign_in_intent", 6L), new sc4("auth_api_credentials_save_account_linking_token", 3L), new sc4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
