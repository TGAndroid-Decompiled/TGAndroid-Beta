package defpackage;
public abstract class fuf {
    public static final euf a = new Object();
    public static final euf b;

    static {
        euf eufVar = null;
        try {
            eufVar = (euf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = eufVar;
    }
}
