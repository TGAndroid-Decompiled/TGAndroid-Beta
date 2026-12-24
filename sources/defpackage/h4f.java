package defpackage;
public abstract class h4f {
    public static final y3f a = new Object();
    public static final y3f b;

    static {
        y3f y3fVar = null;
        try {
            y3fVar = (y3f) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = y3fVar;
    }
}
