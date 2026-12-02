package defpackage;
public abstract class n1e {
    public static final h1e a;
    public static final h1e b;

    static {
        h1e h1eVar = null;
        try {
            h1eVar = (h1e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = h1eVar;
        b = new Object();
    }
}
