package defpackage;
public abstract class fte {
    public static final wse a = new Object();
    public static final wse b;

    static {
        wse wseVar = null;
        try {
            wseVar = (wse) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = wseVar;
    }
}
