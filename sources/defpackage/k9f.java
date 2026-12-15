package defpackage;
public abstract class k9f {
    public static final y8f a;
    public static final y8f b;

    static {
        y8f y8fVar = null;
        try {
            y8fVar = (y8f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = y8fVar;
        b = new Object();
    }
}
