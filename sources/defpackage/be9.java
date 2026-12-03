package defpackage;
public abstract class be9 {
    public static final ce9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (ce9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static zj2 a(Class cls) {
        a.getClass();
        return new zj2(cls);
    }
}
