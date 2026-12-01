package defpackage;
public abstract class j0e {
    public static final d0e a;
    public static final d0e b;

    static {
        d0e d0eVar = null;
        try {
            d0eVar = (d0e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = d0eVar;
        b = new Object();
    }
}
