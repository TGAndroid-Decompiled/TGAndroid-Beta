package defpackage;
public abstract class hs7 {
    public static final gs7 a;
    public static final gs7 b;

    static {
        u59 u59Var = u59.c;
        gs7 gs7Var = null;
        try {
            gs7Var = (gs7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = gs7Var;
        b = new Object();
    }
}
