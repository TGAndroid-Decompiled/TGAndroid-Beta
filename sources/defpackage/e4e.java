package defpackage;
public abstract class e4e {
    public static final x3e a;
    public static final x3e b;

    static {
        x3e x3eVar = null;
        try {
            x3eVar = (x3e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = x3eVar;
        b = new Object();
    }
}
