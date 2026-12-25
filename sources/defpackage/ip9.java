package defpackage;
public abstract class ip9 {
    public static final jp9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (jp9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static ym2 a(Class cls) {
        a.getClass();
        return new ym2(cls);
    }
}
