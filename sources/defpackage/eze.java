package defpackage;
public abstract class eze {
    public static epc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (epc) newInstance;
        } catch (IllegalAccessException e) {
            zv9.c("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            zv9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            zv9.c("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
