package defpackage;
public abstract class bpd {
    public static final ga4 a;
    public static final ga4 b;
    public static final ga4[] c;

    static {
        ga4 ga4Var = new ga4("GET_CREDENTIAL", 1L);
        a = ga4Var;
        ga4 ga4Var2 = new ga4("CREDENTIAL_REGISTRY", 1L);
        ga4 ga4Var3 = new ga4("CLEAR_REGISTRY", 2L);
        ga4 ga4Var4 = new ga4("CLEAR_CREATION_OPTIONS", 1L);
        ga4 ga4Var5 = new ga4("CLEAR_CREDENTIAL_STATE", 1L);
        ga4 ga4Var6 = new ga4("CREATE_CREDENTIAL", 3L);
        b = ga4Var6;
        c = new ga4[]{ga4Var, ga4Var2, ga4Var3, ga4Var4, ga4Var5, ga4Var6, new ga4("REGISTER_CREATION_OPTIONS", 1L), new ga4("REGISTER_EXPORT", 1L), new ga4("IMPORT_CREDENTIALS", 1L), new ga4("SIGNAL_CREDENTIAL_STATE", 1L), new ga4("CLEAR_EXPORT", 1L), new ga4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new ga4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new ga4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
