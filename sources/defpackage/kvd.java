package defpackage;
public abstract class kvd {
    public static final bvd a = new Object();
    public static final bvd b;

    static {
        bvd bvdVar = null;
        try {
            bvdVar = (bvd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = bvdVar;
    }
}
