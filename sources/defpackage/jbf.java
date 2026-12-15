package defpackage;
public abstract class jbf {
    public static final nbf a;
    public static final nbf b;

    static {
        nbf nbfVar = null;
        try {
            nbfVar = (nbf) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = nbfVar;
        b = new Object();
    }
}
