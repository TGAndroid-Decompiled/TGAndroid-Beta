package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class qnc extends jj5 {
    public static qnc H;
    public static final gl2 I = new gl2((byte) 29);
    public final Application G;

    public qnc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final onc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        if (this.G != null) {
            return j(cls);
        }
        Application application = (Application) b43Var.b(I);
        if (application != null) {
            return k(cls, application);
        }
        if (!pl.class.isAssignableFrom(cls)) {
            return nxe.a(cls);
        }
        nf6.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final onc j(Class cls) {
        Application application = this.G;
        if (application != null) {
            return k(cls, application);
        }
        qkc.e("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final onc k(Class cls, Application application) {
        if (pl.class.isAssignableFrom(cls)) {
            try {
                onc oncVar = (onc) cls.getConstructor(Application.class).newInstance(application);
                oncVar.getClass();
                return oncVar;
            } catch (IllegalAccessException e) {
                cx9.f("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                cx9.f("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                cx9.f("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                cx9.f("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return nxe.a(cls);
    }
}
