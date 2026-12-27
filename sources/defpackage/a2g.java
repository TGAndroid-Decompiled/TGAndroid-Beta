package defpackage;
public abstract class a2g {
    public static final u1g a;
    public static final u1g b;

    static {
        u1g u1gVar = null;
        try {
            u1gVar = (u1g) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = u1gVar;
        b = new Object();
    }
}
