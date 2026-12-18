package defpackage;
public abstract class po9 {
    public static final qo9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (qo9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static xl2 a(Class cls) {
        a.getClass();
        return new xl2(cls);
    }
}
