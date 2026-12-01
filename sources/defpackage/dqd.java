package defpackage;
public abstract class dqd {
    public static final upd a = new Object();
    public static final upd b;

    static {
        upd updVar = null;
        try {
            updVar = (upd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = updVar;
    }
}
