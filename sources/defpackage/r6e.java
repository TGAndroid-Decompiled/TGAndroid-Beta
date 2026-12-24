package defpackage;
public abstract class r6e {
    public static final pg4 a;
    public static final pg4[] b;

    static {
        pg4 pg4Var = new pg4("fpnv_exchange_credential_response_for_phone_number_api", -1, 1L, true);
        pg4 pg4Var2 = new pg4("fpnv_get_consent_screen_intent", -1, 1L, true);
        pg4 pg4Var3 = new pg4("fpnv_get_digital_credential_payload_api", -1, 1L, true);
        pg4 pg4Var4 = new pg4("fpnv_get_verification_support_info", -1, 1L, true);
        a = pg4Var4;
        b = new pg4[]{pg4Var, pg4Var2, pg4Var3, pg4Var4, new pg4("fpnv_test_sessions", -1, 1L, true), new pg4("fpnv_verify_phone_number", -1, 1L, true)};
    }
}
