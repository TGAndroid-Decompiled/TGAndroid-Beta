package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class nqf extends pqf {
    public static nqf d;
    public static final mqf e = new Object();
    public final Application c;

    public nqf(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override
    public final kqf a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        w7g.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final kqf b(Class cls, Application application) {
        if (qm.class.isAssignableFrom(cls)) {
            try {
                kqf kqfVar = (kqf) cls.getConstructor(Application.class).newInstance(application);
                kqfVar.getClass();
                return kqfVar;
            } catch (IllegalAccessException e2) {
                gp9.c("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                gp9.c("Cannot create an instance of ", cls, e3);
                return null;
            } catch (NoSuchMethodException e4) {
                gp9.c("Cannot create an instance of ", cls, e4);
                return null;
            } catch (InvocationTargetException e5) {
                gp9.c("Cannot create an instance of ", cls, e5);
                return null;
            }
        }
        return x1i.a(cls);
    }

    @Override
    public final kqf y(Class cls, m23 m23Var) {
        m23Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) m23Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!qm.class.isAssignableFrom(cls)) {
            return x1i.a(cls);
        }
        qf6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
