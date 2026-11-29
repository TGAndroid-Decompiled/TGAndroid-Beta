package defpackage;
public abstract class omf {
    public static final nmf a = new Object();
    public static final nmf b;

    static {
        nmf nmfVar = null;
        try {
            nmfVar = (nmf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = nmfVar;
    }
}
