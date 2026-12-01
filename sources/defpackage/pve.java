package defpackage;
public abstract class pve {
    public static final gve a = new Object();
    public static final gve b;

    static {
        gve gveVar = null;
        try {
            gveVar = (gve) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = gveVar;
    }
}
