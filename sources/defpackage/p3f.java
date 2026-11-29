package defpackage;
public abstract class p3f {
    public static final t3f a;
    public static final t3f b;

    static {
        t3f t3fVar = null;
        try {
            t3fVar = (t3f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = t3fVar;
        b = new Object();
    }
}
