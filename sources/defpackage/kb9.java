package defpackage;
public abstract class kb9 {
    public static final lb9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (lb9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static rj2 a(Class cls) {
        a.getClass();
        return new rj2(cls);
    }
}
