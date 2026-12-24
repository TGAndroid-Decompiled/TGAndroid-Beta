package defpackage;
public abstract class k8e {
    public static final a8e a = new Object();
    public static final a8e b;

    static {
        a8e a8eVar = null;
        try {
            a8eVar = (a8e) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = a8eVar;
    }
}
