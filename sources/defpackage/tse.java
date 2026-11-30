package defpackage;
public abstract class tse {
    public static final kse a = new Object();
    public static final kse b;

    static {
        kse kseVar = null;
        try {
            kseVar = (kse) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = kseVar;
    }
}
