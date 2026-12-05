package defpackage;
public abstract class gq7 {
    public static final fq7 a;
    public static final fq7 b;

    static {
        f39 f39Var = f39.c;
        fq7 fq7Var = null;
        try {
            fq7Var = (fq7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fq7Var;
        b = new Object();
    }
}
