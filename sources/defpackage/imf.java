package defpackage;
public abstract class imf {
    public static final wlf a;
    public static final wlf b;

    static {
        wlf wlfVar = null;
        try {
            wlfVar = (wlf) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = wlfVar;
        b = new Object();
    }
}
