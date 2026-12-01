package defpackage;
public abstract class e4f {
    public static final s3f a;
    public static final s3f b;

    static {
        s3f s3fVar = null;
        try {
            s3fVar = (s3f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = s3fVar;
        b = new Object();
    }
}
