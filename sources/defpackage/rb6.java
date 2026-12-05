package defpackage;
public abstract class rb6 {
    public static final qb6 a;
    public static final qb6 b;

    static {
        f39 f39Var = f39.c;
        qb6 qb6Var = null;
        try {
            qb6Var = (qb6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = qb6Var;
        b = new Object();
    }
}
