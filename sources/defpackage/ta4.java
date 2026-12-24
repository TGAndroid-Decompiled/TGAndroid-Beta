package defpackage;
public abstract class ta4 {
    public static final sa4 a = new Object();
    public static final sa4 b;

    static {
        q79 q79Var = q79.c;
        sa4 sa4Var = null;
        try {
            sa4Var = (sa4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = sa4Var;
    }
}
