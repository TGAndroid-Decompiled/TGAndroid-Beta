package defpackage;
public abstract class uyg {
    public static final nyg a;
    public static final nyg b;

    static {
        nyg nygVar = null;
        try {
            nygVar = (nyg) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = nygVar;
        b = new Object();
    }
}
