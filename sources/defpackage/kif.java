package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class kif extends mif {
    public static kif d;
    public static final jif e = new Object();
    public final Application c;

    public kif(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override
    public final hif M0(Class cls, a43 a43Var) {
        a43Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) a43Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!om.class.isAssignableFrom(cls)) {
            return tth.a(cls);
        }
        ej6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final hif a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        xwf.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final hif b(Class cls, Application application) {
        if (om.class.isAssignableFrom(cls)) {
            try {
                hif hifVar = (hif) cls.getConstructor(Application.class).newInstance(application);
                hifVar.getClass();
                return hifVar;
            } catch (IllegalAccessException e2) {
                yu9.d("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                yu9.d("Cannot create an instance of ", cls, e3);
                return null;
            } catch (NoSuchMethodException e4) {
                yu9.d("Cannot create an instance of ", cls, e4);
                return null;
            } catch (InvocationTargetException e5) {
                yu9.d("Cannot create an instance of ", cls, e5);
                return null;
            }
        }
        return tth.a(cls);
    }
}
