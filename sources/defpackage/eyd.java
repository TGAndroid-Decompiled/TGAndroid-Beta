package defpackage;
public abstract class eyd {
    public static final yxd a;
    public static final yxd b;

    static {
        yxd yxdVar = null;
        try {
            yxdVar = (yxd) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = yxdVar;
        b = new Object();
    }
}
