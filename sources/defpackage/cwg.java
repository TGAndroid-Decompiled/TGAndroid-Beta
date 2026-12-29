package defpackage;
public abstract class cwg {
    public static final wvg a;
    public static final wvg b;

    static {
        wvg wvgVar = null;
        try {
            wvgVar = (wvg) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = wvgVar;
        b = new Object();
    }
}
