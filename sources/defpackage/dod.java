package defpackage;
public abstract class dod {
    public static final ga4 a;
    public static final ga4[] b;

    static {
        ga4 ga4Var = new ga4("fpnv_exchange_credential_response_for_phone_number_api", -1, 1L, true);
        ga4 ga4Var2 = new ga4("fpnv_get_consent_screen_intent", -1, 1L, true);
        ga4 ga4Var3 = new ga4("fpnv_get_digital_credential_payload_api", -1, 1L, true);
        ga4 ga4Var4 = new ga4("fpnv_get_verification_support_info", -1, 1L, true);
        a = ga4Var4;
        b = new ga4[]{ga4Var, ga4Var2, ga4Var3, ga4Var4, new ga4("fpnv_test_sessions", -1, 1L, true), new ga4("fpnv_verify_phone_number", -1, 1L, true)};
    }
}
