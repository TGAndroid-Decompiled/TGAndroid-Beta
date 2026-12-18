package defpackage;
public abstract class mdf {
    public static h2d a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (h2d) newInstance;
        } catch (IllegalAccessException e) {
            xt9.c("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            xt9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            xt9.c("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
