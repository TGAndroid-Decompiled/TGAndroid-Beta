package defpackage;
public abstract class cmf {
    public static final bmf a = new Object();
    public static final bmf b;

    static {
        bmf bmfVar = null;
        try {
            bmfVar = (bmf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = bmfVar;
    }
}
