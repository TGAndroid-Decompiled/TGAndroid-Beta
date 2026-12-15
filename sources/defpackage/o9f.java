package defpackage;
public abstract class o9f {
    public static final c9f a;
    public static final c9f b;

    static {
        c9f c9fVar = null;
        try {
            c9fVar = (c9f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = c9fVar;
        b = new Object();
    }
}
