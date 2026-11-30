package defpackage;
public abstract class i0e {
    public static final b0e a;
    public static final b0e b;

    static {
        b0e b0eVar = null;
        try {
            b0eVar = (b0e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = b0eVar;
        b = new Object();
    }
}
