package defpackage;
public abstract class jo6 {
    public static final io6 a;
    public static final io6 b;

    static {
        y19 y19Var = y19.c;
        io6 io6Var = null;
        try {
            io6Var = (io6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = io6Var;
        b = new Object();
    }
}
