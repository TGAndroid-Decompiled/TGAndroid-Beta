package defpackage;
public abstract class gxd {
    public static final vb4 a;
    public static final vb4[] b;

    static {
        vb4 vb4Var = new vb4("auth_api_credentials_begin_sign_in", 9L);
        vb4 vb4Var2 = new vb4("auth_api_credentials_sign_out", 2L);
        a = vb4Var2;
        b = new vb4[]{vb4Var, vb4Var2, new vb4("auth_api_credentials_authorize", 1L), new vb4("auth_api_credentials_revoke_access", 1L), new vb4("auth_api_credentials_save_password", 4L), new vb4("auth_api_credentials_get_sign_in_intent", 6L), new vb4("auth_api_credentials_save_account_linking_token", 3L), new vb4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
