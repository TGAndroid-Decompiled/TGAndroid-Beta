package defpackage;
public abstract class va4 {
    public static final ua4 a = new Object();
    public static final ua4 b;

    static {
        t59 t59Var = t59.c;
        ua4 ua4Var = null;
        try {
            ua4Var = (ua4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ua4Var;
    }
}
