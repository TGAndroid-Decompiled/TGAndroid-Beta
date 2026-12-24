package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class jvc extends nm5 {
    public static jvc H;
    public static final bm2 I = new bm2((byte) 29);
    public final Application G;

    public jvc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final hvc e(Class cls) {
        Application application = this.G;
        if (application != null) {
            return l(cls, application);
        }
        gic.g("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override
    public final hvc f(Class cls, t43 t43Var) {
        t43Var.getClass();
        if (this.G != null) {
            return e(cls);
        }
        Application application = (Application) t43Var.b(I);
        if (application != null) {
            return l(cls, application);
        }
        if (!cm.class.isAssignableFrom(cls)) {
            return i5f.a(cls);
        }
        vi6.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final hvc l(Class cls, Application application) {
        if (cm.class.isAssignableFrom(cls)) {
            try {
                hvc hvcVar = (hvc) cls.getConstructor(Application.class).newInstance(application);
                hvcVar.getClass();
                return hvcVar;
            } catch (IllegalAccessException e) {
                d0a.h("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                d0a.h("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                d0a.h("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                d0a.h("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return i5f.a(cls);
    }
}
