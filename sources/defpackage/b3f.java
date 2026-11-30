package defpackage;
public abstract class b3f {
    public static final p2f a;
    public static final p2f b;

    static {
        p2f p2fVar = null;
        try {
            p2fVar = (p2f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = p2fVar;
        b = new Object();
    }
}
