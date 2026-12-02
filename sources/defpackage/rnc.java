package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class rnc extends kj5 {
    public static rnc H;
    public static final gl2 I = new gl2((byte) 29);
    public final Application G;

    public rnc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final pnc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        if (this.G != null) {
            return j(cls);
        }
        Application application = (Application) b43Var.b(I);
        if (application != null) {
            return k(cls, application);
        }
        if (!pl.class.isAssignableFrom(cls)) {
            return oxe.a(cls);
        }
        of6.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final pnc j(Class cls) {
        Application application = this.G;
        if (application != null) {
            return k(cls, application);
        }
        rkc.e("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final pnc k(Class cls, Application application) {
        if (pl.class.isAssignableFrom(cls)) {
            try {
                pnc pncVar = (pnc) cls.getConstructor(Application.class).newInstance(application);
                pncVar.getClass();
                return pncVar;
            } catch (IllegalAccessException e) {
                dx9.f("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                dx9.f("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                dx9.f("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                dx9.f("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return oxe.a(cls);
    }
}
