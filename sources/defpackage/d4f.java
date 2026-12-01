package defpackage;
public abstract class d4f {
    public static final r3f a;
    public static final r3f b;

    static {
        r3f r3fVar = null;
        try {
            r3fVar = (r3f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = r3fVar;
        b = new Object();
    }
}
