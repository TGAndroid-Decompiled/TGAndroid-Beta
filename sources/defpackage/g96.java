package defpackage;
public abstract class g96 {
    public static final f96 a;
    public static final f96 b;

    static {
        dz8 dz8Var = dz8.c;
        f96 f96Var = null;
        try {
            f96Var = (f96) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = f96Var;
        b = new Object();
    }
}
