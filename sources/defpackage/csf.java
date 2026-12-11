package defpackage;
public abstract class csf {
    public static final bsf a = new Object();
    public static final bsf b;

    static {
        bsf bsfVar = null;
        try {
            bsfVar = (bsf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = bsfVar;
    }
}
