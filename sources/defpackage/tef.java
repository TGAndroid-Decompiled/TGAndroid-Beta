package defpackage;
public abstract class tef {
    public static g3d a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (g3d) newInstance;
        } catch (IllegalAccessException e) {
            ou9.f("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            ou9.f("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ou9.f("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
