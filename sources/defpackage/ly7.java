package defpackage;
public abstract class ly7 {
    public static final ky7 a;
    public static final ky7 b;

    static {
        oc9 oc9Var = oc9.c;
        ky7 ky7Var = null;
        try {
            ky7Var = (ky7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ky7Var;
        b = new Object();
    }
}
