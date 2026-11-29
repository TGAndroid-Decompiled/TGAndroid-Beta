package defpackage;
public abstract class im6 {
    public static final hm6 a;
    public static final hm6 b;

    static {
        dz8 dz8Var = dz8.c;
        hm6 hm6Var = null;
        try {
            hm6Var = (hm6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = hm6Var;
        b = new Object();
    }
}
