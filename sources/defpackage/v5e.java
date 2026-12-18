package defpackage;
public abstract class v5e {
    public static final l5e a = new Object();
    public static final l5e b;

    static {
        l5e l5eVar = null;
        try {
            l5eVar = (l5e) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = l5eVar;
    }
}
