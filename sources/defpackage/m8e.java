package defpackage;
public abstract class m8e {
    public static final f8e a;
    public static final f8e b;

    static {
        f8e f8eVar = null;
        try {
            f8eVar = (f8e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = f8eVar;
        b = new Object();
    }
}
