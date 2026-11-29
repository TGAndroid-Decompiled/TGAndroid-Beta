package defpackage;
public abstract class tnd {
    public static final jnd a = new Object();
    public static final jnd b;

    static {
        jnd jndVar = null;
        try {
            jndVar = (jnd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = jndVar;
    }
}
