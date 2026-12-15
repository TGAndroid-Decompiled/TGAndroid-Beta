package defpackage;
public abstract class fbf {
    public static final jbf a;
    public static final jbf b;

    static {
        jbf jbfVar = null;
        try {
            jbfVar = (jbf) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = jbfVar;
        b = new Object();
    }
}
