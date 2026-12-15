package defpackage;
public abstract class ovd {
    public static final fvd a = new Object();
    public static final fvd b;

    static {
        fvd fvdVar = null;
        try {
            fvdVar = (fvd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = fvdVar;
    }
}
