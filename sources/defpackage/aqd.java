package defpackage;
public abstract class aqd {
    public static final bb4 a;
    public static final bb4 b;
    public static final bb4[] c;

    static {
        bb4 bb4Var = new bb4("GET_CREDENTIAL", 1L);
        a = bb4Var;
        bb4 bb4Var2 = new bb4("CREDENTIAL_REGISTRY", 1L);
        bb4 bb4Var3 = new bb4("CLEAR_REGISTRY", 2L);
        bb4 bb4Var4 = new bb4("CLEAR_CREATION_OPTIONS", 1L);
        bb4 bb4Var5 = new bb4("CLEAR_CREDENTIAL_STATE", 1L);
        bb4 bb4Var6 = new bb4("CREATE_CREDENTIAL", 3L);
        b = bb4Var6;
        c = new bb4[]{bb4Var, bb4Var2, bb4Var3, bb4Var4, bb4Var5, bb4Var6, new bb4("REGISTER_CREATION_OPTIONS", 1L), new bb4("REGISTER_EXPORT", 1L), new bb4("IMPORT_CREDENTIALS", 1L), new bb4("SIGNAL_CREDENTIAL_STATE", 1L), new bb4("CLEAR_EXPORT", 1L), new bb4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new bb4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new bb4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
