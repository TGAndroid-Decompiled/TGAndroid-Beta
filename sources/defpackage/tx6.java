package defpackage;
public abstract class tx6 {
    public static final sx6 a;
    public static final sx6 b;

    static {
        gd9 gd9Var = gd9.c;
        sx6 sx6Var = null;
        try {
            sx6Var = (sx6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = sx6Var;
        b = new Object();
    }
}
