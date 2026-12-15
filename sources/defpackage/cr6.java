package defpackage;
public abstract class cr6 {
    public static final br6 a;
    public static final br6 b;

    static {
        u59 u59Var = u59.c;
        br6 br6Var = null;
        try {
            br6Var = (br6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = br6Var;
        b = new Object();
    }
}
