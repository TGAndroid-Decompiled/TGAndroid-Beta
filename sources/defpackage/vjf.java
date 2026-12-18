package defpackage;
public abstract class vjf {
    public static final jjf a;
    public static final jjf b;

    static {
        jjf jjfVar = null;
        try {
            jjfVar = (jjf) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = jjfVar;
        b = new Object();
    }
}
