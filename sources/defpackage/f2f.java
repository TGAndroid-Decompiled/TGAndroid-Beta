package defpackage;
public abstract class f2f {
    public static yrc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (yrc) newInstance;
        } catch (IllegalAccessException e) {
            hy9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            hy9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            hy9.d("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
