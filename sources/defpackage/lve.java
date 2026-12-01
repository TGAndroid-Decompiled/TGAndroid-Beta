package defpackage;
public abstract class lve {
    public static final cve a = new Object();
    public static final cve b;

    static {
        cve cveVar = null;
        try {
            cveVar = (cve) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = cveVar;
    }
}
