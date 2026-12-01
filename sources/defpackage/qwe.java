package defpackage;
public abstract class qwe {
    public static umc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (umc) newInstance;
        } catch (IllegalAccessException e) {
            ew9.g("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            ew9.g("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ew9.g("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
