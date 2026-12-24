package defpackage;
public abstract class h9e {
    public static final b9e a;
    public static final b9e b;

    static {
        b9e b9eVar = null;
        try {
            b9eVar = (b9e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = b9eVar;
        b = new Object();
    }
}
