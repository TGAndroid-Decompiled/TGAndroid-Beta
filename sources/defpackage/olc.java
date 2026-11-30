package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class olc extends sh5 {
    public static olc H;
    public static final ak2 I = new ak2((byte) 29);
    public final Application G;

    public olc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final mlc f(Class cls, o23 o23Var) {
        o23Var.getClass();
        if (this.G != null) {
            return g(cls);
        }
        Application application = (Application) o23Var.b(I);
        if (application != null) {
            return l(cls, application);
        }
        if (!il.class.isAssignableFrom(cls)) {
            return jve.a(cls);
        }
        wd6.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final mlc g(Class cls) {
        Application application = this.G;
        if (application != null) {
            return l(cls, application);
        }
        fhc.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final mlc l(Class cls, Application application) {
        if (il.class.isAssignableFrom(cls)) {
            try {
                mlc mlcVar = (mlc) cls.getConstructor(Application.class).newInstance(application);
                mlcVar.getClass();
                return mlcVar;
            } catch (IllegalAccessException e) {
                bv9.g("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                bv9.g("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                bv9.g("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                bv9.g("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return jve.a(cls);
    }
}
