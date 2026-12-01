package defpackage;
public abstract class d94 {
    public static final c94 a = new Object();
    public static final c94 b;

    static {
        h19 h19Var = h19.c;
        c94 c94Var = null;
        try {
            c94Var = (c94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = c94Var;
    }
}
