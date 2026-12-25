package defpackage;
public abstract class mk6 {
    public static final lk6 a;
    public static final lk6 b;

    static {
        gd9 gd9Var = gd9.c;
        lk6 lk6Var = null;
        try {
            lk6Var = (lk6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = lk6Var;
        b = new Object();
    }
}
