package defpackage;
public abstract class s4g {
    public static final l4g a;
    public static final l4g b;

    static {
        l4g l4gVar = null;
        try {
            l4gVar = (l4g) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = l4gVar;
        b = new Object();
    }
}
