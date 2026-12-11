package defpackage;
public abstract class hsd {
    public static final hb4 a;
    public static final hb4 b;
    public static final hb4[] c;

    static {
        hb4 hb4Var = new hb4("GET_CREDENTIAL", 1L);
        a = hb4Var;
        hb4 hb4Var2 = new hb4("CREDENTIAL_REGISTRY", 1L);
        hb4 hb4Var3 = new hb4("CLEAR_REGISTRY", 2L);
        hb4 hb4Var4 = new hb4("CLEAR_CREATION_OPTIONS", 1L);
        hb4 hb4Var5 = new hb4("CLEAR_CREDENTIAL_STATE", 1L);
        hb4 hb4Var6 = new hb4("CREATE_CREDENTIAL", 3L);
        b = hb4Var6;
        c = new hb4[]{hb4Var, hb4Var2, hb4Var3, hb4Var4, hb4Var5, hb4Var6, new hb4("REGISTER_CREATION_OPTIONS", 1L), new hb4("REGISTER_EXPORT", 1L), new hb4("IMPORT_CREDENTIALS", 1L), new hb4("SIGNAL_CREDENTIAL_STATE", 1L), new hb4("CLEAR_EXPORT", 1L), new hb4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new hb4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new hb4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
