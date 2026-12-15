package defpackage;
public abstract class huf {
    public static final guf a = new Object();
    public static final guf b;

    static {
        guf gufVar = null;
        try {
            gufVar = (guf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = gufVar;
    }
}
