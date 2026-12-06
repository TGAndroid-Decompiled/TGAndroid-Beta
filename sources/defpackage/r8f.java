package defpackage;
public abstract class r8f {
    public static final v8f a;
    public static final v8f b;

    static {
        v8f v8fVar = null;
        try {
            v8fVar = (v8f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = v8fVar;
        b = new Object();
    }
}
