package defpackage;
public abstract class mq7 {
    public static final lq7 a;
    public static final lq7 b;

    static {
        o39 o39Var = o39.c;
        lq7 lq7Var = null;
        try {
            lq7Var = (lq7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = lq7Var;
        b = new Object();
    }
}
