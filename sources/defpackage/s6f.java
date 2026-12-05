package defpackage;
public abstract class s6f {
    public static final g6f a;
    public static final g6f b;

    static {
        g6f g6fVar = null;
        try {
            g6fVar = (g6f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = g6fVar;
        b = new Object();
    }
}
