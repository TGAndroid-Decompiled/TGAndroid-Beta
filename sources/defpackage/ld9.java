package defpackage;
public abstract class ld9 {
    public static final md9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (md9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static mj2 a(Class cls) {
        a.getClass();
        return new mj2(cls);
    }
}
