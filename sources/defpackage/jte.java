package defpackage;
public abstract class jte {
    public static ekc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (ekc) newInstance;
        } catch (IllegalAccessException e) {
            eu9.k("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            eu9.k("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            eu9.k("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
