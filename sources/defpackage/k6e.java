package defpackage;
public abstract class k6e {
    public static final d6e a;
    public static final d6e b;

    static {
        d6e d6eVar = null;
        try {
            d6eVar = (d6e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = d6eVar;
        b = new Object();
    }
}
