package defpackage;
public abstract class i6h {
    public static final b6h a;
    public static final b6h b;

    static {
        b6h b6hVar = null;
        try {
            b6hVar = (b6h) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = b6hVar;
        b = new Object();
    }
}
