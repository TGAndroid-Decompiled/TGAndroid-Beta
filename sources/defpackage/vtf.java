package defpackage;
public abstract class vtf {
    public static final utf a = new Object();
    public static final utf b;

    static {
        utf utfVar = null;
        try {
            utfVar = (utf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = utfVar;
    }
}
