package defpackage;
public abstract class h3e {
    public static final b3e a;
    public static final b3e b;

    static {
        b3e b3eVar = null;
        try {
            b3eVar = (b3e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = b3eVar;
        b = new Object();
    }
}
