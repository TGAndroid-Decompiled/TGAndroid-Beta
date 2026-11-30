package defpackage;
public abstract class l86 {
    public static final k86 a;
    public static final k86 b;

    static {
        uy8 uy8Var = uy8.c;
        k86 k86Var = null;
        try {
            k86Var = (k86) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = k86Var;
        b = new Object();
    }
}
