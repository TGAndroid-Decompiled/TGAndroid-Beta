package defpackage;
public abstract class uri {
    public static final tri a = new Object();
    public static final tri b;

    static {
        tri triVar = null;
        try {
            triVar = (tri) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = triVar;
    }
}
