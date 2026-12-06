package defpackage;
public abstract class jrd {
    public static final eb4 a;
    public static final eb4[] b;

    static {
        eb4 eb4Var = new eb4("auth_api_credentials_begin_sign_in", 9L);
        eb4 eb4Var2 = new eb4("auth_api_credentials_sign_out", 2L);
        a = eb4Var2;
        b = new eb4[]{eb4Var, eb4Var2, new eb4("auth_api_credentials_authorize", 1L), new eb4("auth_api_credentials_revoke_access", 1L), new eb4("auth_api_credentials_save_password", 4L), new eb4("auth_api_credentials_get_sign_in_intent", 6L), new eb4("auth_api_credentials_save_account_linking_token", 3L), new eb4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
