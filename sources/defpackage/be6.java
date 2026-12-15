package defpackage;
public abstract class be6 {
    public static final ae6 a;
    public static final ae6 b;

    static {
        w59 w59Var = w59.c;
        ae6 ae6Var = null;
        try {
            ae6Var = (ae6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ae6Var;
        b = new Object();
    }
}
