package defpackage;
public abstract class vqf {
    public static final ig4 a;
    public static final ig4 b;
    public static final ig4[] c;

    static {
        ig4 ig4Var = new ig4("GET_CREDENTIAL", 1L);
        a = ig4Var;
        ig4 ig4Var2 = new ig4("CREDENTIAL_REGISTRY", 1L);
        ig4 ig4Var3 = new ig4("CLEAR_REGISTRY", 2L);
        ig4 ig4Var4 = new ig4("CLEAR_CREATION_OPTIONS", 1L);
        ig4 ig4Var5 = new ig4("CLEAR_CREDENTIAL_STATE", 1L);
        ig4 ig4Var6 = new ig4("CREATE_CREDENTIAL", 3L);
        b = ig4Var6;
        c = new ig4[]{ig4Var, ig4Var2, ig4Var3, ig4Var4, ig4Var5, ig4Var6, new ig4("REGISTER_CREATION_OPTIONS", 1L), new ig4("REGISTER_EXPORT", 1L), new ig4("IMPORT_CREDENTIALS", 1L), new ig4("SIGNAL_CREDENTIAL_STATE", 1L), new ig4("CLEAR_EXPORT", 1L), new ig4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new ig4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new ig4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
