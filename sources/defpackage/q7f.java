package defpackage;
public abstract class q7f {
    public static final e7f a;
    public static final e7f b;

    static {
        e7f e7fVar = null;
        try {
            e7fVar = (e7f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = e7fVar;
        b = new Object();
    }
}
