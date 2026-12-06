package defpackage;
public abstract class ize {
    public static lpc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (lpc) newInstance;
        } catch (IllegalAccessException e) {
            kw9.f("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            kw9.f("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            kw9.f("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
