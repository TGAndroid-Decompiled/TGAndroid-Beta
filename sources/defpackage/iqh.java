package defpackage;
public abstract class iqh {
    public static final hqh a = new Object();
    public static final hqh b;

    static {
        hqh hqhVar = null;
        try {
            hqhVar = (hqh) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = hqhVar;
    }
}
