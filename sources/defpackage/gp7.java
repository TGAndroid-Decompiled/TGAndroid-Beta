package defpackage;
public abstract class gp7 {
    public static final fp7 a;
    public static final fp7 b;

    static {
        g19 g19Var = g19.c;
        fp7 fp7Var = null;
        try {
            fp7Var = (fp7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fp7Var;
        b = new Object();
    }
}
