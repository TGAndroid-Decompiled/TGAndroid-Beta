package defpackage;
public abstract class m9f {
    public static final a9f a;
    public static final a9f b;

    static {
        a9f a9fVar = null;
        try {
            a9fVar = (a9f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = a9fVar;
        b = new Object();
    }
}
