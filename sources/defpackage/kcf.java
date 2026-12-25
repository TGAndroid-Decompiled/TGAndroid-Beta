package defpackage;
public abstract class kcf {
    public static final bcf a = new Object();
    public static final bcf b;

    static {
        bcf bcfVar = null;
        try {
            bcfVar = (bcf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = bcfVar;
    }
}
