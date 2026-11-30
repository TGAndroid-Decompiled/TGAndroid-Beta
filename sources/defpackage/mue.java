package defpackage;
public abstract class mue {
    public static final due a = new Object();
    public static final due b;

    static {
        due dueVar = null;
        try {
            dueVar = (due) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = dueVar;
    }
}
