package defpackage;
public abstract class mwe {
    public static nmc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (nmc) newInstance;
        } catch (IllegalAccessException e) {
            aw9.g("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            aw9.g("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            aw9.g("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
