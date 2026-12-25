package defpackage;
public abstract class b7e {
    public static final r6e a = new Object();
    public static final r6e b;

    static {
        r6e r6eVar = null;
        try {
            r6eVar = (r6e) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = r6eVar;
    }
}
