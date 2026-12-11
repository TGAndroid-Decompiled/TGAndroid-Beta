package defpackage;
public abstract class c9f {
    public static final g9f a;
    public static final g9f b;

    static {
        g9f g9fVar = null;
        try {
            g9fVar = (g9f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = g9fVar;
        b = new Object();
    }
}
