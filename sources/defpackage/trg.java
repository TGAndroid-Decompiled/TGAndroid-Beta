package defpackage;
public abstract class trg {
    public static final sa4 a;
    public static final sa4[] b;

    static {
        sa4 sa4Var = new sa4("fpnv_exchange_credential_response_for_phone_number_api", -1, 1L, true);
        sa4 sa4Var2 = new sa4("fpnv_get_consent_screen_intent", -1, 1L, true);
        sa4 sa4Var3 = new sa4("fpnv_get_digital_credential_payload_api", -1, 1L, true);
        sa4 sa4Var4 = new sa4("fpnv_get_verification_support_info", -1, 1L, true);
        a = sa4Var4;
        b = new sa4[]{sa4Var, sa4Var2, sa4Var3, sa4Var4, new sa4("fpnv_test_sessions", -1, 1L, true), new sa4("fpnv_verify_phone_number", -1, 1L, true)};
    }
}
