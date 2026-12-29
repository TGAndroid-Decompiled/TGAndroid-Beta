package defpackage;
public abstract class akg {
    public static final tc4 a;
    public static final tc4[] b;

    static {
        tc4 tc4Var = new tc4("fpnv_exchange_credential_response_for_phone_number_api", -1, 1L, true);
        tc4 tc4Var2 = new tc4("fpnv_get_consent_screen_intent", -1, 1L, true);
        tc4 tc4Var3 = new tc4("fpnv_get_digital_credential_payload_api", -1, 1L, true);
        tc4 tc4Var4 = new tc4("fpnv_get_verification_support_info", -1, 1L, true);
        a = tc4Var4;
        b = new tc4[]{tc4Var, tc4Var2, tc4Var3, tc4Var4, new tc4("fpnv_test_sessions", -1, 1L, true), new tc4("fpnv_verify_phone_number", -1, 1L, true)};
    }
}
