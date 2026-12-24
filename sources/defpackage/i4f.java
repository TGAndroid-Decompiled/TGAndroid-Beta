package defpackage;
public abstract class i4f {
    public static final z3f a = new Object();
    public static final z3f b;

    static {
        z3f z3fVar = null;
        try {
            z3fVar = (z3f) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = z3fVar;
    }
}
