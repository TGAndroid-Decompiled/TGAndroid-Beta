package defpackage;
public abstract class ptd {
    public static final gtd a = new Object();
    public static final gtd b;

    static {
        gtd gtdVar = null;
        try {
            gtdVar = (gtd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = gtdVar;
    }
}
