package defpackage;
public abstract class m0e {
    public static final g0e a;
    public static final g0e b;

    static {
        g0e g0eVar = null;
        try {
            g0eVar = (g0e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = g0eVar;
        b = new Object();
    }
}
