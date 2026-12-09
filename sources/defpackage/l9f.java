package defpackage;
public abstract class l9f {
    public static final p9f a;
    public static final p9f b;

    static {
        p9f p9fVar = null;
        try {
            p9fVar = (p9f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = p9fVar;
        b = new Object();
    }
}
