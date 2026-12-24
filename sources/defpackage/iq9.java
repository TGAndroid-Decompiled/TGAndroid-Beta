package defpackage;
public abstract class iq9 {
    public static final jq9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (jq9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static an2 a(Class cls) {
        a.getClass();
        return new an2(cls);
    }
}
