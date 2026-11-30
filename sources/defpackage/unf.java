package defpackage;
public abstract class unf {
    public static final tnf a = new Object();
    public static final tnf b;

    static {
        tnf tnfVar = null;
        try {
            tnfVar = (tnf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = tnfVar;
    }
}
