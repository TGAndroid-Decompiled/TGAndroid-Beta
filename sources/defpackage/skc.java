package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class skc extends jh5 {
    public static skc H;
    public static final yk2 I = new yk2((byte) 29);
    public final Application G;

    public skc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final qkc f(Class cls, k33 k33Var) {
        k33Var.getClass();
        if (this.G != null) {
            return j(cls);
        }
        Application application = (Application) k33Var.b(I);
        if (application != null) {
            return l(cls, application);
        }
        if (!im.class.isAssignableFrom(cls)) {
            return aue.a(cls);
        }
        no5.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final qkc j(Class cls) {
        Application application = this.G;
        if (application != null) {
            return l(cls, application);
        }
        xjc.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final qkc l(Class cls, Application application) {
        if (im.class.isAssignableFrom(cls)) {
            try {
                qkc qkcVar = (qkc) cls.getConstructor(Application.class).newInstance(application);
                qkcVar.getClass();
                return qkcVar;
            } catch (IllegalAccessException e) {
                ou9.h("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                ou9.h("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                ou9.h("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                ou9.h("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return aue.a(cls);
    }
}
