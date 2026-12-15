package defpackage;
public abstract class h2f {
    public static asc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (asc) newInstance;
        } catch (IllegalAccessException e) {
            jy9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            jy9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            jy9.d("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
