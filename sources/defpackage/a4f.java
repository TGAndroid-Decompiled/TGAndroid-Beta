package defpackage;
public abstract class a4f {
    public static final o3f a;
    public static final o3f b;

    static {
        o3f o3fVar = null;
        try {
            o3fVar = (o3f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = o3fVar;
        b = new Object();
    }
}
