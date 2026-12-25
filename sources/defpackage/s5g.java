package defpackage;
public abstract class s5g {
    public static final r5g a = new Object();
    public static final r5g b;

    static {
        r5g r5gVar = null;
        try {
            r5gVar = (r5g) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = r5gVar;
    }
}
