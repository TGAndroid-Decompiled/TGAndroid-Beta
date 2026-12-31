package defpackage;
public abstract class c7i {
    public static final q6i a;
    public static final q6i b;

    static {
        q6i q6iVar = null;
        try {
            q6iVar = (q6i) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = q6iVar;
        b = new Object();
    }
}
