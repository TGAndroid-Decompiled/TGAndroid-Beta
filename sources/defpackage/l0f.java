package defpackage;
public abstract class l0f {
    public static final c0f a = new Object();
    public static final c0f b;

    static {
        c0f c0fVar = null;
        try {
            c0fVar = (c0f) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = c0fVar;
    }
}
