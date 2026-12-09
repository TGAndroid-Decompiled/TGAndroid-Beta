package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class hqc extends dl5 {
    public static hqc H;
    public static final pl2 I = new pl2((byte) 29);
    public final Application G;

    public hqc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final fqc e(Class cls, m43 m43Var) {
        m43Var.getClass();
        if (this.G != null) {
            return h(cls);
        }
        Application application = (Application) m43Var.b(I);
        if (application != null) {
            return j(cls, application);
        }
        if (!cm.class.isAssignableFrom(cls)) {
            return f0f.a(cls);
        }
        jh6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final fqc h(Class cls) {
        Application application = this.G;
        if (application != null) {
            return j(cls, application);
        }
        ffc.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final fqc j(Class cls, Application application) {
        if (cm.class.isAssignableFrom(cls)) {
            try {
                fqc fqcVar = (fqc) cls.getConstructor(Application.class).newInstance(application);
                fqcVar.getClass();
                return fqcVar;
            } catch (IllegalAccessException e) {
                gx9.i("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                gx9.i("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                gx9.i("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                gx9.i("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return f0f.a(cls);
    }
}
