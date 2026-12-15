package defpackage;
public abstract class gs7 {
    public static final fs7 a;
    public static final fs7 b;

    static {
        t59 t59Var = t59.c;
        fs7 fs7Var = null;
        try {
            fs7Var = (fs7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fs7Var;
        b = new Object();
    }
}
