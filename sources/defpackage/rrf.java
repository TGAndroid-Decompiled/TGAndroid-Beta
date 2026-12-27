package defpackage;
public abstract class rrf {
    public static final hrf a = new Object();
    public static final hrf b;

    static {
        hrf hrfVar = null;
        try {
            hrfVar = (hrf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = hrfVar;
    }
}
