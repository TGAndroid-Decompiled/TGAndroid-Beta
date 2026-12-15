package defpackage;
public abstract class c8e {
    public static final v7e a;
    public static final v7e b;

    static {
        v7e v7eVar = null;
        try {
            v7eVar = (v7e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = v7eVar;
        b = new Object();
    }
}
