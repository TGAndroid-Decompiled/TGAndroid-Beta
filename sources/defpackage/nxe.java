package defpackage;
public abstract class nxe {
    public static pnc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (pnc) newInstance;
        } catch (IllegalAccessException e) {
            dx9.f("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            dx9.f("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            dx9.f("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
