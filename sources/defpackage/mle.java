package defpackage;
public abstract class mle {
    public static final fle a;
    public static final fle b;

    static {
        fle fleVar = null;
        try {
            fleVar = (fle) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fleVar;
        b = new Object();
    }
}
