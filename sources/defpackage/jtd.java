package defpackage;
public abstract class jtd {
    public static final atd a = new Object();
    public static final atd b;

    static {
        atd atdVar = null;
        try {
            atdVar = (atd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = atdVar;
    }
}
