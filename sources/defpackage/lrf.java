package defpackage;
public abstract class lrf {
    public static final krf a = new Object();
    public static final krf b;

    static {
        krf krfVar = null;
        try {
            krfVar = (krf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = krfVar;
    }
}
