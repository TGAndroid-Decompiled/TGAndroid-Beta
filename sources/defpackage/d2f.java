package defpackage;
public abstract class d2f {
    public static wrc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (wrc) newInstance;
        } catch (IllegalAccessException e) {
            gy9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            gy9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            gy9.d("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
