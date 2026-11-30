package defpackage;
public abstract class i1f {
    public static final w0f a;
    public static final w0f b;

    static {
        w0f w0fVar = null;
        try {
            w0fVar = (w0f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = w0fVar;
        b = new Object();
    }
}
