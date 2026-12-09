package defpackage;
public abstract class a4e {
    public static final u3e a;
    public static final u3e b;

    static {
        u3e u3eVar = null;
        try {
            u3eVar = (u3e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = u3eVar;
        b = new Object();
    }
}
