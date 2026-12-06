package defpackage;
public abstract class hye {
    public static final yxe a = new Object();
    public static final yxe b;

    static {
        yxe yxeVar = null;
        try {
            yxeVar = (yxe) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = yxeVar;
    }
}
