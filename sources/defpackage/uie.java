package defpackage;
public abstract class uie {
    public static final oie a;
    public static final oie b;

    static {
        oie oieVar = null;
        try {
            oieVar = (oie) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = oieVar;
        b = new Object();
    }
}
