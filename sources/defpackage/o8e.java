package defpackage;
public abstract class o8e {
    public static final h8e a;
    public static final h8e b;

    static {
        h8e h8eVar = null;
        try {
            h8eVar = (h8e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = h8eVar;
        b = new Object();
    }
}
