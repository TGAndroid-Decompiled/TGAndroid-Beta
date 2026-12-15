package defpackage;
public abstract class mvd {
    public static final dvd a = new Object();
    public static final dvd b;

    static {
        dvd dvdVar = null;
        try {
            dvdVar = (dvd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = dvdVar;
    }
}
