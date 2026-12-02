package defpackage;
public abstract class drd {
    public static final uqd a = new Object();
    public static final uqd b;

    static {
        uqd uqdVar = null;
        try {
            uqdVar = (uqd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = uqdVar;
    }
}
