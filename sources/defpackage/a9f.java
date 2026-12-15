package defpackage;
public abstract class a9f {
    public static final o8f a;
    public static final o8f b;

    static {
        o8f o8fVar = null;
        try {
            o8fVar = (o8f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = o8fVar;
        b = new Object();
    }
}
