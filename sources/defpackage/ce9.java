package defpackage;
public abstract class ce9 {
    public static final de9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (de9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static ak2 a(Class cls) {
        a.getClass();
        return new ak2(cls);
    }
}
