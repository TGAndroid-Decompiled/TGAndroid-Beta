package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class gpc extends tj5 {
    public static gpc H;
    public static final gl2 I = new gl2((byte) 29);
    public final Application G;

    public gpc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final epc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        if (this.G != null) {
            return j(cls);
        }
        Application application = (Application) b43Var.b(I);
        if (application != null) {
            return k(cls, application);
        }
        if (!ql.class.isAssignableFrom(cls)) {
            return eze.a(cls);
        }
        zf6.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final epc j(Class cls) {
        Application application = this.G;
        if (application != null) {
            return k(cls, application);
        }
        ucc.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final epc k(Class cls, Application application) {
        if (ql.class.isAssignableFrom(cls)) {
            try {
                epc epcVar = (epc) cls.getConstructor(Application.class).newInstance(application);
                epcVar.getClass();
                return epcVar;
            } catch (IllegalAccessException e) {
                zv9.c("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                zv9.c("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                zv9.c("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                zv9.c("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return eze.a(cls);
    }
}
