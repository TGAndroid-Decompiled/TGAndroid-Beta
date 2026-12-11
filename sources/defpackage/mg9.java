package defpackage;
public abstract class mg9 {
    public static final ng9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (ng9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static ik2 a(Class cls) {
        a.getClass();
        return new ik2(cls);
    }
}
