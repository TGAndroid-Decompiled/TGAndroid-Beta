package defpackage;
public abstract class gnh {
    public static final xmh a = new Object();
    public static final xmh b;

    static {
        xmh xmhVar = null;
        try {
            xmhVar = (xmh) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = xmhVar;
    }
}
