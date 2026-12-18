package defpackage;
public abstract class gbf {
    public static final xaf a = new Object();
    public static final xaf b;

    static {
        xaf xafVar = null;
        try {
            xafVar = (xaf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = xafVar;
    }
}
