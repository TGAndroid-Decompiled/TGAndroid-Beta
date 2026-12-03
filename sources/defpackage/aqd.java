package defpackage;
public abstract class aqd {
    public static final ab4 a;
    public static final ab4 b;
    public static final ab4[] c;

    static {
        ab4 ab4Var = new ab4("GET_CREDENTIAL", 1L);
        a = ab4Var;
        ab4 ab4Var2 = new ab4("CREDENTIAL_REGISTRY", 1L);
        ab4 ab4Var3 = new ab4("CLEAR_REGISTRY", 2L);
        ab4 ab4Var4 = new ab4("CLEAR_CREATION_OPTIONS", 1L);
        ab4 ab4Var5 = new ab4("CLEAR_CREDENTIAL_STATE", 1L);
        ab4 ab4Var6 = new ab4("CREATE_CREDENTIAL", 3L);
        b = ab4Var6;
        c = new ab4[]{ab4Var, ab4Var2, ab4Var3, ab4Var4, ab4Var5, ab4Var6, new ab4("REGISTER_CREATION_OPTIONS", 1L), new ab4("REGISTER_EXPORT", 1L), new ab4("IMPORT_CREDENTIALS", 1L), new ab4("SIGNAL_CREDENTIAL_STATE", 1L), new ab4("CLEAR_EXPORT", 1L), new ab4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new ab4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new ab4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
