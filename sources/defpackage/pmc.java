package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class pmc extends pi5 {
    public static pmc H;
    public static final tk2 I = new tk2((byte) 29);
    public final Application G;

    public pmc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final nmc c(Class cls, i33 i33Var) {
        i33Var.getClass();
        if (this.G != null) {
            return i(cls);
        }
        Application application = (Application) i33Var.b(I);
        if (application != null) {
            return k(cls, application);
        }
        if (!hl.class.isAssignableFrom(cls)) {
            return mwe.a(cls);
        }
        te6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final nmc i(Class cls) {
        Application application = this.G;
        if (application != null) {
            return k(cls, application);
        }
        hic.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final nmc k(Class cls, Application application) {
        if (hl.class.isAssignableFrom(cls)) {
            try {
                nmc nmcVar = (nmc) cls.getConstructor(Application.class).newInstance(application);
                nmcVar.getClass();
                return nmcVar;
            } catch (IllegalAccessException e) {
                aw9.g("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                aw9.g("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                aw9.g("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                aw9.g("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return mwe.a(cls);
    }
}
