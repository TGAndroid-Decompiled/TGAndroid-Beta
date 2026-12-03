package defpackage;
public abstract class vp7 {
    public static final up7 a;
    public static final up7 b;

    static {
        x19 x19Var = x19.c;
        up7 up7Var = null;
        try {
            up7Var = (up7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = up7Var;
        b = new Object();
    }
}
