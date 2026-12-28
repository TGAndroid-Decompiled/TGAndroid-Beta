package defpackage;
public abstract class jgg {
    public static final sc4 a;
    public static final sc4[] b;

    static {
        sc4 sc4Var = new sc4("fpnv_exchange_credential_response_for_phone_number_api", -1, 1L, true);
        sc4 sc4Var2 = new sc4("fpnv_get_consent_screen_intent", -1, 1L, true);
        sc4 sc4Var3 = new sc4("fpnv_get_digital_credential_payload_api", -1, 1L, true);
        sc4 sc4Var4 = new sc4("fpnv_get_verification_support_info", -1, 1L, true);
        a = sc4Var4;
        b = new sc4[]{sc4Var, sc4Var2, sc4Var3, sc4Var4, new sc4("fpnv_test_sessions", -1, 1L, true), new sc4("fpnv_verify_phone_number", -1, 1L, true)};
    }
}
