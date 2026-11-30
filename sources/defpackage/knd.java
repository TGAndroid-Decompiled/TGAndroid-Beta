package defpackage;
public abstract class knd {
    public static final l94 a;
    public static final l94[] b;

    static {
        l94 l94Var = new l94("auth_api_credentials_begin_sign_in", 9L);
        l94 l94Var2 = new l94("auth_api_credentials_sign_out", 2L);
        a = l94Var2;
        b = new l94[]{l94Var, l94Var2, new l94("auth_api_credentials_authorize", 1L), new l94("auth_api_credentials_revoke_access", 1L), new l94("auth_api_credentials_save_password", 4L), new l94("auth_api_credentials_get_sign_in_intent", 6L), new l94("auth_api_credentials_save_account_linking_token", 3L), new l94("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
