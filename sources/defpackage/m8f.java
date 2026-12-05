package defpackage;
public abstract class m8f {
    public static final q8f a;
    public static final q8f b;

    static {
        q8f q8fVar = null;
        try {
            q8fVar = (q8f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = q8fVar;
        b = new Object();
    }
}
