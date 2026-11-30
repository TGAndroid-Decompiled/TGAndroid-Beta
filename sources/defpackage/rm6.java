package defpackage;
public abstract class rm6 {
    public static final qm6 a;
    public static final qm6 b;

    static {
        d09 d09Var = d09.c;
        qm6 qm6Var = null;
        try {
            qm6Var = (qm6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = qm6Var;
        b = new Object();
    }
}
