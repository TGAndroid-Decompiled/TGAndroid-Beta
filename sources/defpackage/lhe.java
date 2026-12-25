package defpackage;
public abstract class lhe {
    public static final fhe a;
    public static final fhe b;

    static {
        fhe fheVar = null;
        try {
            fheVar = (fhe) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fheVar;
        b = new Object();
    }
}
