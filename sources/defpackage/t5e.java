package defpackage;
public abstract class t5e {
    public static final m5e a;
    public static final m5e b;

    static {
        m5e m5eVar = null;
        try {
            m5eVar = (m5e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = m5eVar;
        b = new Object();
    }
}
