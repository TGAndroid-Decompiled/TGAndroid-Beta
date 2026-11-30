package defpackage;
public abstract class o96 {
    public static final n96 a;
    public static final n96 b;

    static {
        d09 d09Var = d09.c;
        n96 n96Var = null;
        try {
            n96Var = (n96) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = n96Var;
        b = new Object();
    }
}
