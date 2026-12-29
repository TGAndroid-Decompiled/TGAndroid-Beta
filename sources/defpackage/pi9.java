package defpackage;
public abstract class pi9 {
    public static final qi9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (qi9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static fk2 a(Class cls) {
        a.getClass();
        return new fk2(cls);
    }
}
