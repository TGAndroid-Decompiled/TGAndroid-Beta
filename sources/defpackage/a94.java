package defpackage;
public abstract class a94 {
    public static final z84 a = new Object();
    public static final z84 b;

    static {
        dz8 dz8Var = dz8.c;
        z84 z84Var = null;
        try {
            z84Var = (z84) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = z84Var;
    }
}
