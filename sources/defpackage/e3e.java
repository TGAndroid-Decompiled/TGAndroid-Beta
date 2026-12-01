package defpackage;
public abstract class e3e {
    public static final x2e a;
    public static final x2e b;

    static {
        x2e x2eVar = null;
        try {
            x2eVar = (x2e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = x2eVar;
        b = new Object();
    }
}
