package defpackage;
public abstract class a3e {
    public static final t2e a;
    public static final t2e b;

    static {
        t2e t2eVar = null;
        try {
            t2eVar = (t2e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = t2eVar;
        b = new Object();
    }
}
