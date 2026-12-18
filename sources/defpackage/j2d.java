package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class j2d extends l2d {
    public static j2d d;
    public static final c5g e = new c5g((byte) 29);
    public final Application c;

    public j2d(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override
    public final h2d a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        nhc.i("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final h2d b(Class cls, Application application) {
        if (dm.class.isAssignableFrom(cls)) {
            try {
                h2d h2dVar = (h2d) cls.getConstructor(Application.class).newInstance(application);
                h2dVar.getClass();
                return h2dVar;
            } catch (IllegalAccessException e2) {
                xt9.c("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                xt9.c("Cannot create an instance of ", cls, e3);
                return null;
            } catch (NoSuchMethodException e4) {
                xt9.c("Cannot create an instance of ", cls, e4);
                return null;
            } catch (InvocationTargetException e5) {
                xt9.c("Cannot create an instance of ", cls, e5);
                return null;
            }
        }
        return mdf.a(cls);
    }

    @Override
    public final h2d n(Class cls, b63 b63Var) {
        b63Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) b63Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!dm.class.isAssignableFrom(cls)) {
            return mdf.a(cls);
        }
        nn6.k("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
