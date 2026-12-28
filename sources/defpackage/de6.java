package defpackage;
public abstract class de6 {
    public static final ce6 a;
    public static final ce6 b;

    static {
        f59 f59Var = f59.c;
        ce6 ce6Var = null;
        try {
            ce6Var = (ce6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ce6Var;
        b = new Object();
    }
}
