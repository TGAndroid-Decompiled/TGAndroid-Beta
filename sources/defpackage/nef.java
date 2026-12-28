package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class nef extends pef {
    public static nef d;
    public static final mef e = new Object();
    public final Application c;

    public nef(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override
    public final kef L0(Class cls, z33 z33Var) {
        z33Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) z33Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!om.class.isAssignableFrom(cls)) {
            return zph.a(cls);
        }
        ji6.l("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final kef a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        qwf.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final kef b(Class cls, Application application) {
        if (om.class.isAssignableFrom(cls)) {
            try {
                kef kefVar = (kef) cls.getConstructor(Application.class).newInstance(application);
                kefVar.getClass();
                return kefVar;
            } catch (IllegalAccessException e2) {
                dm9.d("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                dm9.d("Cannot create an instance of ", cls, e3);
                return null;
            } catch (NoSuchMethodException e4) {
                dm9.d("Cannot create an instance of ", cls, e4);
                return null;
            } catch (InvocationTargetException e5) {
                dm9.d("Cannot create an instance of ", cls, e5);
                return null;
            }
        }
        return zph.a(cls);
    }
}
