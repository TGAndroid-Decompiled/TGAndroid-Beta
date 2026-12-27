package defpackage;
public abstract class o5h {
    public static final c5h a;
    public static final c5h b;

    static {
        c5h c5hVar = null;
        try {
            c5hVar = (c5h) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = c5hVar;
        b = new Object();
    }
}
