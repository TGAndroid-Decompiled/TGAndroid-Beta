package defpackage;
public abstract class fd9 {
    public static final gd9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (gd9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static ti2 a(Class cls) {
        a.getClass();
        return new ti2(cls);
    }
}
