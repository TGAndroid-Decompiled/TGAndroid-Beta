package defpackage;
public abstract class u5f {
    public static final y5f a;
    public static final y5f b;

    static {
        y5f y5fVar = null;
        try {
            y5fVar = (y5f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = y5fVar;
        b = new Object();
    }
}
