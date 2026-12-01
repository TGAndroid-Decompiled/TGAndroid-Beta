package defpackage;
public abstract class ma6 {
    public static final la6 a;
    public static final la6 b;

    static {
        d19 d19Var = d19.c;
        la6 la6Var = null;
        try {
            la6Var = (la6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = la6Var;
        b = new Object();
    }
}
