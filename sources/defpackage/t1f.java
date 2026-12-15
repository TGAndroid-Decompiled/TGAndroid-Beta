package defpackage;
public abstract class t1f {
    public static orc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (orc) newInstance;
        } catch (IllegalAccessException e) {
            dy9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            dy9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            dy9.d("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
