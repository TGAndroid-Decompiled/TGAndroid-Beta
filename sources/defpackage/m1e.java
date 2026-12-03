package defpackage;
public abstract class m1e {
    public static final g1e a;
    public static final g1e b;

    static {
        g1e g1eVar = null;
        try {
            g1eVar = (g1e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = g1eVar;
        b = new Object();
    }
}
