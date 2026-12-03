package defpackage;
public abstract class d4e {
    public static final w3e a;
    public static final w3e b;

    static {
        w3e w3eVar = null;
        try {
            w3eVar = (w3e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = w3eVar;
        b = new Object();
    }
}
