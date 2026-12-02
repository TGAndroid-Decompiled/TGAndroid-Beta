package defpackage;
public abstract class c5f {
    public static final q4f a;
    public static final q4f b;

    static {
        q4f q4fVar = null;
        try {
            q4fVar = (q4f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = q4fVar;
        b = new Object();
    }
}
