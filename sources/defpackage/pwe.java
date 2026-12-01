package defpackage;
public abstract class pwe {
    public static qmc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (qmc) newInstance;
        } catch (IllegalAccessException e) {
            dw9.g("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            dw9.g("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            dw9.g("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
