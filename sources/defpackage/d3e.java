package defpackage;
public abstract class d3e {
    public static final w2e a;
    public static final w2e b;

    static {
        w2e w2eVar = null;
        try {
            w2eVar = (w2e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = w2eVar;
        b = new Object();
    }
}
