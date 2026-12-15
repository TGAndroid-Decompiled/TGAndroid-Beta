package defpackage;
public abstract class avd {
    public static final rud a = new Object();
    public static final rud b;

    static {
        rud rudVar = null;
        try {
            rudVar = (rud) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = rudVar;
    }
}
