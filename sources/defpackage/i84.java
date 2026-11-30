package defpackage;
public abstract class i84 {
    public static final h84 a = new Object();
    public static final h84 b;

    static {
        d09 d09Var = d09.c;
        h84 h84Var = null;
        try {
            h84Var = (h84) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = h84Var;
    }
}
