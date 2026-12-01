package defpackage;
public abstract class tof {
    public static final sof a = new Object();
    public static final sof b;

    static {
        sof sofVar = null;
        try {
            sofVar = (sof) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = sofVar;
    }
}
