package defpackage;
public abstract class pmd {
    public static final da4 a;
    public static final da4 b;
    public static final da4[] c;

    static {
        da4 da4Var = new da4("GET_CREDENTIAL", 1L);
        a = da4Var;
        da4 da4Var2 = new da4("CREDENTIAL_REGISTRY", 1L);
        da4 da4Var3 = new da4("CLEAR_REGISTRY", 2L);
        da4 da4Var4 = new da4("CLEAR_CREATION_OPTIONS", 1L);
        da4 da4Var5 = new da4("CLEAR_CREDENTIAL_STATE", 1L);
        da4 da4Var6 = new da4("CREATE_CREDENTIAL", 3L);
        b = da4Var6;
        c = new da4[]{da4Var, da4Var2, da4Var3, da4Var4, da4Var5, da4Var6, new da4("REGISTER_CREATION_OPTIONS", 1L), new da4("REGISTER_EXPORT", 1L), new da4("IMPORT_CREDENTIALS", 1L), new da4("SIGNAL_CREDENTIAL_STATE", 1L), new da4("CLEAR_EXPORT", 1L), new da4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new da4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new da4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
