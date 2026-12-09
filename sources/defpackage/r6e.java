package defpackage;
public abstract class r6e {
    public static final k6e a;
    public static final k6e b;

    static {
        k6e k6eVar = null;
        try {
            k6eVar = (k6e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = k6eVar;
        b = new Object();
    }
}
