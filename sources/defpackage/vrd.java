package defpackage;
public abstract class vrd {
    public static final eb4 a;
    public static final eb4 b;
    public static final eb4[] c;

    static {
        eb4 eb4Var = new eb4("GET_CREDENTIAL", 1L);
        a = eb4Var;
        eb4 eb4Var2 = new eb4("CREDENTIAL_REGISTRY", 1L);
        eb4 eb4Var3 = new eb4("CLEAR_REGISTRY", 2L);
        eb4 eb4Var4 = new eb4("CLEAR_CREATION_OPTIONS", 1L);
        eb4 eb4Var5 = new eb4("CLEAR_CREDENTIAL_STATE", 1L);
        eb4 eb4Var6 = new eb4("CREATE_CREDENTIAL", 3L);
        b = eb4Var6;
        c = new eb4[]{eb4Var, eb4Var2, eb4Var3, eb4Var4, eb4Var5, eb4Var6, new eb4("REGISTER_CREATION_OPTIONS", 1L), new eb4("REGISTER_EXPORT", 1L), new eb4("IMPORT_CREDENTIALS", 1L), new eb4("SIGNAL_CREDENTIAL_STATE", 1L), new eb4("CLEAR_EXPORT", 1L), new eb4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new eb4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new eb4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
