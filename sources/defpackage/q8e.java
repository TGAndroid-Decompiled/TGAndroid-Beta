package defpackage;
public abstract class q8e {
    public static final j8e a;
    public static final j8e b;

    static {
        j8e j8eVar = null;
        try {
            j8eVar = (j8e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = j8eVar;
        b = new Object();
    }
}
