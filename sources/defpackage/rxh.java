package defpackage;
public abstract class rxh {
    public static final vxh a;
    public static final vxh b;

    static {
        vxh vxhVar = null;
        try {
            vxhVar = (vxh) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = vxhVar;
        b = new Object();
    }
}
