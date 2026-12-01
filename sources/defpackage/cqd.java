package defpackage;
public abstract class cqd {
    public static final tpd a = new Object();
    public static final tpd b;

    static {
        tpd tpdVar = null;
        try {
            tpdVar = (tpd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = tpdVar;
    }
}
