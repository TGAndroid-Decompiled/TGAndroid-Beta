package defpackage;
public abstract class ab9 {
    public static final bb9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (bb9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static si2 a(Class cls) {
        a.getClass();
        return new si2(cls);
    }
}
