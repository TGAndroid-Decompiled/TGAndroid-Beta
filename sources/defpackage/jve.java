package defpackage;
public abstract class jve {
    public static mlc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (mlc) newInstance;
        } catch (IllegalAccessException e) {
            bv9.g("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            bv9.g("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            bv9.g("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
