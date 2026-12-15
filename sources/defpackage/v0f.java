package defpackage;
public abstract class v0f {
    public static final m0f a = new Object();
    public static final m0f b;

    static {
        m0f m0fVar = null;
        try {
            m0fVar = (m0f) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = m0fVar;
    }
}
