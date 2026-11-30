package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class gkc extends og5 {
    public static gkc H;
    public static final zj2 I = new zj2((byte) 29);
    public final Application G;

    public gkc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final ekc f(Class cls) {
        Application application = this.G;
        if (application != null) {
            return k(cls, application);
        }
        n1d.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override
    public final ekc g(Class cls, n23 n23Var) {
        n23Var.getClass();
        if (this.G != null) {
            return f(cls);
        }
        Application application = (Application) n23Var.b(I);
        if (application != null) {
            return k(cls, application);
        }
        if (!hl.class.isAssignableFrom(cls)) {
            return jte.a(cls);
        }
        kr5.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final ekc k(Class cls, Application application) {
        if (hl.class.isAssignableFrom(cls)) {
            try {
                ekc ekcVar = (ekc) cls.getConstructor(Application.class).newInstance(application);
                ekcVar.getClass();
                return ekcVar;
            } catch (IllegalAccessException e) {
                eu9.k("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                eu9.k("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                eu9.k("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                eu9.k("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return jte.a(cls);
    }
}
