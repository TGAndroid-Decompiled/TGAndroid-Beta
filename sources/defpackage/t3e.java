package defpackage;
public abstract class t3e {
    public static final n3e a;
    public static final n3e b;

    static {
        n3e n3eVar = null;
        try {
            n3eVar = (n3e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = n3eVar;
        b = new Object();
    }
}
