package defpackage;
public abstract class rrf {
    public static final qrf a = new Object();
    public static final qrf b;

    static {
        qrf qrfVar = null;
        try {
            qrfVar = (qrf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = qrfVar;
    }
}
