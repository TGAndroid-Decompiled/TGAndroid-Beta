package defpackage;
public abstract class oyh {
    public static final fyh a = new Object();
    public static final fyh b;

    static {
        fyh fyhVar = null;
        try {
            fyhVar = (fyh) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = fyhVar;
    }
}
