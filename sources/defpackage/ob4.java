package defpackage;
public abstract class ob4 {
    public static final nb4 a = new Object();
    public static final nb4 b;

    static {
        f59 f59Var = f59.c;
        nb4 nb4Var = null;
        try {
            nb4Var = (nb4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = nb4Var;
    }
}
