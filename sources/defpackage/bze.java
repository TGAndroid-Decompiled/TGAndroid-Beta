package defpackage;
public abstract class bze {
    public static final sye a = new Object();
    public static final sye b;

    static {
        sye syeVar = null;
        try {
            syeVar = (sye) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = syeVar;
    }
}
