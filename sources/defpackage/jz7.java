package defpackage;
public abstract class jz7 {
    public static final iz7 a;
    public static final iz7 b;

    static {
        gd9 gd9Var = gd9.c;
        iz7 iz7Var = null;
        try {
            iz7Var = (iz7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = iz7Var;
        b = new Object();
    }
}
