package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class asc extends am5 {
    public static asc H;
    public static final bm2 I = new bm2((byte) 29);
    public final Application G;

    public asc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final yrc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        if (this.G != null) {
            return g(cls);
        }
        Application application = (Application) x43Var.b(I);
        if (application != null) {
            return i(cls, application);
        }
        if (!cm.class.isAssignableFrom(cls)) {
            return f2f.a(cls);
        }
        hi6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final yrc g(Class cls) {
        Application application = this.G;
        if (application != null) {
            return i(cls, application);
        }
        pfc.g("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final yrc i(Class cls, Application application) {
        if (cm.class.isAssignableFrom(cls)) {
            try {
                yrc yrcVar = (yrc) cls.getConstructor(Application.class).newInstance(application);
                yrcVar.getClass();
                return yrcVar;
            } catch (IllegalAccessException e) {
                hy9.d("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                hy9.d("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                hy9.d("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                hy9.d("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return f2f.a(cls);
    }
}
