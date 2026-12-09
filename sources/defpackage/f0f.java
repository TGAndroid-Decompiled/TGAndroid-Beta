package defpackage;
public abstract class f0f {
    public static fqc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (fqc) newInstance;
        } catch (IllegalAccessException e) {
            gx9.i("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            gx9.i("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            gx9.i("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
