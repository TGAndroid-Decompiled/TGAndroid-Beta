package defpackage;
public abstract class rxf {
    public static final qxf a = new Object();
    public static final qxf b;

    static {
        qxf qxfVar = null;
        try {
            qxfVar = (qxf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = qxfVar;
    }
}
