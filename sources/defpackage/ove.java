package defpackage;
public abstract class ove {
    public static final fve a = new Object();
    public static final fve b;

    static {
        fve fveVar = null;
        try {
            fveVar = (fve) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = fveVar;
    }
}
