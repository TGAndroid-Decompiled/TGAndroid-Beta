package defpackage;
public abstract class hbf {
    public static final lbf a;
    public static final lbf b;

    static {
        lbf lbfVar = null;
        try {
            lbfVar = (lbf) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = lbfVar;
        b = new Object();
    }
}
