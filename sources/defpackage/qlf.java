package defpackage;
public abstract class qlf {
    public static final ulf a;
    public static final ulf b;

    static {
        ulf ulfVar = null;
        try {
            ulfVar = (ulf) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ulfVar;
        b = new Object();
    }
}
