package defpackage;
public abstract class d3f {
    public static final h3f a;
    public static final h3f b;

    static {
        h3f h3fVar = null;
        try {
            h3fVar = (h3f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = h3fVar;
        b = new Object();
    }
}
