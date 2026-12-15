package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class qrc extends xl5 {
    public static qrc H;
    public static final bm2 I = new bm2((byte) 29);
    public final Application G;

    public qrc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final orc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        if (this.G != null) {
            return g(cls);
        }
        Application application = (Application) x43Var.b(I);
        if (application != null) {
            return i(cls, application);
        }
        if (!cm.class.isAssignableFrom(cls)) {
            return t1f.a(cls);
        }
        ei6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final orc g(Class cls) {
        Application application = this.G;
        if (application != null) {
            return i(cls, application);
        }
        gfc.g("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final orc i(Class cls, Application application) {
        if (cm.class.isAssignableFrom(cls)) {
            try {
                orc orcVar = (orc) cls.getConstructor(Application.class).newInstance(application);
                orcVar.getClass();
                return orcVar;
            } catch (IllegalAccessException e) {
                dy9.d("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                dy9.d("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                dy9.d("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                dy9.d("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return t1f.a(cls);
    }
}
