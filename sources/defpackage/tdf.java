package defpackage;
public abstract class tdf {
    public static final kdf a = new Object();
    public static final kdf b;

    static {
        kdf kdfVar = null;
        try {
            kdfVar = (kdf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = kdfVar;
    }
}
