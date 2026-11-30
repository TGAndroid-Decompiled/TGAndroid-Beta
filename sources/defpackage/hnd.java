package defpackage;
public abstract class hnd {
    public static final xmd a = new Object();
    public static final xmd b;

    static {
        xmd xmdVar = null;
        try {
            xmdVar = (xmd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = xmdVar;
    }
}
