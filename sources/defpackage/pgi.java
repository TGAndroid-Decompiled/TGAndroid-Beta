package defpackage;
public abstract class pgi {
    public static final ogi a = new Object();
    public static final ogi b;

    static {
        ogi ogiVar = null;
        try {
            ogiVar = (ogi) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ogiVar;
    }
}
