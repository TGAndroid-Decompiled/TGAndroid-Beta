package defpackage;
public abstract class l5e {
    public static final f5e a;
    public static final f5e b;

    static {
        f5e f5eVar = null;
        try {
            f5eVar = (f5e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = f5eVar;
        b = new Object();
    }
}
