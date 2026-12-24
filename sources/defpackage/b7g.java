package defpackage;
public abstract class b7g {
    public static final a7g a = new Object();
    public static final a7g b;

    static {
        a7g a7gVar = null;
        try {
            a7gVar = (a7g) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = a7gVar;
    }
}
