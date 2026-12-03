package defpackage;
public abstract class fb6 {
    public static final eb6 a;
    public static final eb6 b;

    static {
        x19 x19Var = x19.c;
        eb6 eb6Var = null;
        try {
            eb6Var = (eb6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = eb6Var;
        b = new Object();
    }
}
