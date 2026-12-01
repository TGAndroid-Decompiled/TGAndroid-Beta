package defpackage;
public abstract class e94 {
    public static final d94 a = new Object();
    public static final d94 b;

    static {
        g19 g19Var = g19.c;
        d94 d94Var = null;
        try {
            d94Var = (d94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = d94Var;
    }
}
