package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class t4d extends v4d {
    public static t4d d;
    public static final o7g e = new o7g((byte) 29);
    public final Application c;

    public t4d(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override
    public final r4d a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        yid.d("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final r4d b(Class cls, Application application) {
        if (dn.class.isAssignableFrom(cls)) {
            try {
                r4d r4dVar = (r4d) cls.getConstructor(Application.class).newInstance(application);
                r4dVar.getClass();
                return r4dVar;
            } catch (IllegalAccessException e2) {
                ov9.c("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                ov9.c("Cannot create an instance of ", cls, e3);
                return null;
            } catch (NoSuchMethodException e4) {
                ov9.c("Cannot create an instance of ", cls, e4);
                return null;
            } catch (InvocationTargetException e5) {
                ov9.c("Cannot create an instance of ", cls, e5);
                return null;
            }
        }
        return zff.a(cls);
    }

    @Override
    public final r4d h(Class cls, f73 f73Var) {
        f73Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) f73Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!dn.class.isAssignableFrom(cls)) {
            return zff.a(cls);
        }
        wo6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
