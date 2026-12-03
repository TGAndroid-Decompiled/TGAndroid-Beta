package defpackage;
public abstract class nxe {
    public static onc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (onc) newInstance;
        } catch (IllegalAccessException e) {
            cx9.f("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            cx9.f("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            cx9.f("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
