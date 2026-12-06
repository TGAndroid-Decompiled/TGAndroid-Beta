package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class npc extends zj5 {
    public static npc H;
    public static final ll2 I = new ll2((byte) 29);
    public final Application G;

    public npc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final lpc e(Class cls, g43 g43Var) {
        g43Var.getClass();
        if (this.G != null) {
            return h(cls);
        }
        Application application = (Application) g43Var.b(I);
        if (application != null) {
            return j(cls, application);
        }
        if (!vl.class.isAssignableFrom(cls)) {
            return ize.a(cls);
        }
        eg6.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final lpc h(Class cls) {
        Application application = this.G;
        if (application != null) {
            return j(cls, application);
        }
        lec.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final lpc j(Class cls, Application application) {
        if (vl.class.isAssignableFrom(cls)) {
            try {
                lpc lpcVar = (lpc) cls.getConstructor(Application.class).newInstance(application);
                lpcVar.getClass();
                return lpcVar;
            } catch (IllegalAccessException e) {
                kw9.f("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                kw9.f("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                kw9.f("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                kw9.f("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return ize.a(cls);
    }
}
