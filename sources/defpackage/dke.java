package defpackage;
public abstract class dke {
    public static final wje a;
    public static final wje b;

    static {
        wje wjeVar = null;
        try {
            wjeVar = (wje) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = wjeVar;
        b = new Object();
    }
}
