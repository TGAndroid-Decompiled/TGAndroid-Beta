package defpackage;
public abstract class itg {
    public static final ysg a = new Object();
    public static final ysg b;

    static {
        ysg ysgVar = null;
        try {
            ysgVar = (ysg) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ysgVar;
    }
}
