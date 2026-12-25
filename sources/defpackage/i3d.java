package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class i3d extends k3d {
    public static i3d d;
    public static final f6g e = new f6g((byte) 29);
    public final Application c;

    public i3d(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override
    public final g3d a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        bid.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final g3d b(Class cls, Application application) {
        if (dn.class.isAssignableFrom(cls)) {
            try {
                g3d g3dVar = (g3d) cls.getConstructor(Application.class).newInstance(application);
                g3dVar.getClass();
                return g3dVar;
            } catch (IllegalAccessException e2) {
                ou9.f("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                ou9.f("Cannot create an instance of ", cls, e3);
                return null;
            } catch (NoSuchMethodException e4) {
                ou9.f("Cannot create an instance of ", cls, e4);
                return null;
            } catch (InvocationTargetException e5) {
                ou9.f("Cannot create an instance of ", cls, e5);
                return null;
            }
        }
        return tef.a(cls);
    }

    @Override
    public final g3d h(Class cls, d73 d73Var) {
        d73Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) d73Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!dn.class.isAssignableFrom(cls)) {
            return tef.a(cls);
        }
        to6.k("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
