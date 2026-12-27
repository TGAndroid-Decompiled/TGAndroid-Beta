package defpackage;
public abstract class j7h {
    public static final n7h a;
    public static final n7h b;

    static {
        n7h n7hVar = null;
        try {
            n7hVar = (n7h) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = n7hVar;
        b = new Object();
    }
}
