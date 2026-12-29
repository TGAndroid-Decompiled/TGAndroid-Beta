package defpackage;
public abstract class k1i {
    public static final o1i a;
    public static final o1i b;

    static {
        o1i o1iVar = null;
        try {
            o1iVar = (o1i) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = o1iVar;
        b = new Object();
    }
}
