package defpackage;
public abstract class dof {
    public static final hof a;
    public static final hof b;

    static {
        hof hofVar = null;
        try {
            hofVar = (hof) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = hofVar;
        b = new Object();
    }
}
