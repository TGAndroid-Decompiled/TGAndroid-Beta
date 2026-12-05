package defpackage;
public abstract class hf9 {
    public static final if9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (if9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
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
