package defpackage;
public abstract class lod {
    public static final ga4 a;
    public static final ga4[] b;

    static {
        ga4 ga4Var = new ga4("auth_api_credentials_begin_sign_in", 9L);
        ga4 ga4Var2 = new ga4("auth_api_credentials_sign_out", 2L);
        a = ga4Var2;
        b = new ga4[]{ga4Var, ga4Var2, new ga4("auth_api_credentials_authorize", 1L), new ga4("auth_api_credentials_revoke_access", 1L), new ga4("auth_api_credentials_save_password", 4L), new ga4("auth_api_credentials_get_sign_in_intent", 6L), new ga4("auth_api_credentials_save_account_linking_token", 3L), new ga4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
