package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class smc extends qi5 {
    public static smc H;
    public static final tk2 I = new tk2((byte) 29);
    public final Application G;

    public smc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final qmc c(Class cls, i33 i33Var) {
        i33Var.getClass();
        if (this.G != null) {
            return i(cls);
        }
        Application application = (Application) i33Var.b(I);
        if (application != null) {
            return k(cls, application);
        }
        if (!hl.class.isAssignableFrom(cls)) {
            return pwe.a(cls);
        }
        ue6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final qmc i(Class cls) {
        Application application = this.G;
        if (application != null) {
            return k(cls, application);
        }
        kic.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final qmc k(Class cls, Application application) {
        if (hl.class.isAssignableFrom(cls)) {
            try {
                qmc qmcVar = (qmc) cls.getConstructor(Application.class).newInstance(application);
                qmcVar.getClass();
                return qmcVar;
            } catch (IllegalAccessException e) {
                dw9.g("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                dw9.g("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                dw9.g("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                dw9.g("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return pwe.a(cls);
    }
}
