package defpackage;
public abstract class ksf {
    public static final jsf a = new Object();
    public static final jsf b;

    static {
        jsf jsfVar = null;
        try {
            jsfVar = (jsf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = jsfVar;
    }
}
