package defpackage;
public abstract class juf {
    public static final iuf a = new Object();
    public static final iuf b;

    static {
        iuf iufVar = null;
        try {
            iufVar = (iuf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = iufVar;
    }
}
