package defpackage;
public abstract class ref {
    public static final vef a;
    public static final vef b;

    static {
        vef vefVar = null;
        try {
            vefVar = (vef) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = vefVar;
        b = new Object();
    }
}
