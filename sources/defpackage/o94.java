package defpackage;
public abstract class o94 {
    public static final n94 a = new Object();
    public static final n94 b;

    static {
        q19 q19Var = q19.c;
        n94 n94Var = null;
        try {
            n94Var = (n94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = n94Var;
    }
}
