package defpackage;
public abstract class h7f {
    public static final v6f a;
    public static final v6f b;

    static {
        v6f v6fVar = null;
        try {
            v6fVar = (v6f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = v6fVar;
        b = new Object();
    }
}
