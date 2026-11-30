package defpackage;
public abstract class v4f {
    public static final z4f a;
    public static final z4f b;

    static {
        z4f z4fVar = null;
        try {
            z4fVar = (z4f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = z4fVar;
        b = new Object();
    }
}
