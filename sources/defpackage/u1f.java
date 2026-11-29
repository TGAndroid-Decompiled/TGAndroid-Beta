package defpackage;
public abstract class u1f {
    public static final i1f a;
    public static final i1f b;

    static {
        i1f i1fVar = null;
        try {
            i1fVar = (i1f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = i1fVar;
        b = new Object();
    }
}
