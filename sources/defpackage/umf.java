package defpackage;
public abstract class umf {
    public static final ymf a;
    public static final ymf b;

    static {
        ymf ymfVar = null;
        try {
            ymfVar = (ymf) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ymfVar;
        b = new Object();
    }
}
