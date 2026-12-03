package defpackage;
public abstract class b5f {
    public static final p4f a;
    public static final p4f b;

    static {
        p4f p4fVar = null;
        try {
            p4fVar = (p4f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = p4fVar;
        b = new Object();
    }
}
