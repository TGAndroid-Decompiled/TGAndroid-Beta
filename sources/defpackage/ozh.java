package defpackage;
public abstract class ozh {
    public static final czh a;
    public static final czh b;

    static {
        czh czhVar = null;
        try {
            czhVar = (czh) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = czhVar;
        b = new Object();
    }
}
