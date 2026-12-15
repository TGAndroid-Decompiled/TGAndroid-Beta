package defpackage;
public abstract class er6 {
    public static final dr6 a;
    public static final dr6 b;

    static {
        w59 w59Var = w59.c;
        dr6 dr6Var = null;
        try {
            dr6Var = (dr6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = dr6Var;
        b = new Object();
    }
}
