package defpackage;
public abstract class p4g {
    public static final o4g a = new Object();
    public static final o4g b;

    static {
        o4g o4gVar = null;
        try {
            o4gVar = (o4g) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = o4gVar;
    }
}
