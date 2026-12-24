package defpackage;
public abstract class i5f {
    public static hvc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (hvc) newInstance;
        } catch (IllegalAccessException e) {
            d0a.h("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            d0a.h("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            d0a.h("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
