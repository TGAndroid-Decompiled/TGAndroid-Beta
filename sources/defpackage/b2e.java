package defpackage;
public abstract class b2e {
    public static final u1e a;
    public static final u1e b;

    static {
        u1e u1eVar = null;
        try {
            u1eVar = (u1e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = u1eVar;
        b = new Object();
    }
}
