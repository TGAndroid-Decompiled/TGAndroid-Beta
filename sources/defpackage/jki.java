package defpackage;
public abstract class jki {
    public static final iki a = new Object();
    public static final iki b;

    static {
        iki ikiVar = null;
        try {
            ikiVar = (iki) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ikiVar;
    }
}
