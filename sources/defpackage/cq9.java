package defpackage;
public abstract class cq9 {
    public static final dq9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (dq9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static sm2 a(Class cls) {
        a.getClass();
        return new sm2(cls);
    }
}
