package defpackage;
public abstract class crd {
    public static final tqd a = new Object();
    public static final tqd b;

    static {
        tqd tqdVar = null;
        try {
            tqdVar = (tqd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = tqdVar;
    }
}
