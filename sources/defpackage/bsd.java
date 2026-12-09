package defpackage;
public abstract class bsd {
    public static final ib4 a;
    public static final ib4[] b;

    static {
        ib4 ib4Var = new ib4("auth_api_credentials_begin_sign_in", 9L);
        ib4 ib4Var2 = new ib4("auth_api_credentials_sign_out", 2L);
        a = ib4Var2;
        b = new ib4[]{ib4Var, ib4Var2, new ib4("auth_api_credentials_authorize", 1L), new ib4("auth_api_credentials_revoke_access", 1L), new ib4("auth_api_credentials_save_password", 4L), new ib4("auth_api_credentials_get_sign_in_intent", 6L), new ib4("auth_api_credentials_save_account_linking_token", 3L), new ib4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
