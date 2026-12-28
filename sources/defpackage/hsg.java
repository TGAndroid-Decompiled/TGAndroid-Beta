package defpackage;
public abstract class hsg {
    public static final bsg a;
    public static final bsg b;

    static {
        bsg bsgVar = null;
        try {
            bsgVar = (bsg) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = bsgVar;
        b = new Object();
    }
}
