package defpackage;
public abstract class arh {
    public static final rqh a = new Object();
    public static final rqh b;

    static {
        rqh rqhVar = null;
        try {
            rqhVar = (rqh) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = rqhVar;
    }
}
