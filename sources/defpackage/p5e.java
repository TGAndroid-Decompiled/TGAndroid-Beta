package defpackage;
public abstract class p5e {
    public static final ng4 a;
    public static final ng4[] b;

    static {
        ng4 ng4Var = new ng4("auth_api_credentials_begin_sign_in", 9L);
        ng4 ng4Var2 = new ng4("auth_api_credentials_sign_out", 2L);
        a = ng4Var2;
        b = new ng4[]{ng4Var, ng4Var2, new ng4("auth_api_credentials_authorize", 1L), new ng4("auth_api_credentials_revoke_access", 1L), new ng4("auth_api_credentials_save_password", 4L), new ng4("auth_api_credentials_get_sign_in_intent", 6L), new ng4("auth_api_credentials_save_account_linking_token", 3L), new ng4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
