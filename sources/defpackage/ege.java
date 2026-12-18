package defpackage;
public abstract class ege {
    public static final yfe a;
    public static final yfe b;

    static {
        yfe yfeVar = null;
        try {
            yfeVar = (yfe) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = yfeVar;
        b = new Object();
    }
}
