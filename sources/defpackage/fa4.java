package defpackage;
public abstract class fa4 {
    public static final ea4 a = new Object();
    public static final ea4 b;

    static {
        o49 o49Var = o49.c;
        ea4 ea4Var = null;
        try {
            ea4Var = (ea4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ea4Var;
    }
}
