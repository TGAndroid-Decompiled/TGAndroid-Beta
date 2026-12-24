package defpackage;
public abstract class kf4 {
    public static final jf4 a = new Object();
    public static final jf4 b;

    static {
        ge9 ge9Var = ge9.c;
        jf4 jf4Var = null;
        try {
            jf4Var = (jf4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = jf4Var;
    }
}
