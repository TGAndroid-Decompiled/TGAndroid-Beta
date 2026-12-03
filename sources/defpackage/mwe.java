package defpackage;
public abstract class mwe {
    public static final dwe a = new Object();
    public static final dwe b;

    static {
        dwe dweVar = null;
        try {
            dweVar = (dwe) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = dweVar;
    }
}
