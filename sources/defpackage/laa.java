package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class laa implements k2d {
    public final Application a;
    public final j2d b;
    public final Bundle c;
    public final we6 d;
    public final pp e;

    public laa(Application application, kaa kaaVar, Bundle bundle) {
        j2d j2dVar;
        this.e = kaaVar.g();
        this.d = kaaVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            j2dVar = j2d.d;
            if (j2dVar == null) {
                j2dVar = new j2d(application);
                j2d.d = j2dVar;
            }
        } else {
            j2dVar = new j2d(null);
        }
        this.b = j2dVar;
    }

    @Override
    public final h2d n(Class cls, b63 b63Var) {
        Constructor a;
        h2d b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        b63Var.getClass();
        String str = (String) b63Var.b(pvf.e);
        if (str != null) {
            if (b63Var.b(a3e.a) != null && b63Var.b(a3e.b) != null) {
                Application application2 = (Application) b63Var.b(j2d.e);
                boolean isAssignableFrom = dm.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = maa.a(cls, maa.a);
                } else {
                    a2 = maa.a(cls, maa.b);
                }
                if (a2 == null) {
                    return this.b.n(cls, b63Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return maa.b(cls, a2, application2, a3e.a(b63Var));
                }
                return maa.b(cls, a2, a3e.a(b63Var));
            } else if (this.d != null) {
                we6 we6Var = this.d;
                if (we6Var != null) {
                    boolean isAssignableFrom2 = dm.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = maa.a(cls, maa.a);
                    } else {
                        a = maa.a(cls, maa.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.a(cls);
                        }
                        l2d l2dVar = l2d.b;
                        if (l2dVar == null) {
                            l2dVar = new l2d((byte) 0);
                            l2d.b = l2dVar;
                        }
                        return l2dVar.a(cls);
                    }
                    pp ppVar = this.e;
                    ppVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = ppVar.c(str);
                    Class[] clsArr = daa.f;
                    daa a3 = lkf.a(c, bundle);
                    eaa eaaVar = new eaa(str, a3);
                    eaaVar.a(ppVar, we6Var);
                    ve6 ve6Var = ((gf6) we6Var).b;
                    if (ve6Var != ve6.b && ve6Var.compareTo(ve6.d) < 0) {
                        we6Var.a(new rg3(we6Var, ppVar, (byte) 1));
                    } else {
                        ppVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = maa.b(cls, a, application, a3);
                    } else {
                        b = maa.b(cls, a, a3);
                    }
                    h2d h2dVar = b;
                    h2dVar.getClass();
                    i2d i2dVar = h2dVar.a;
                    if (i2dVar.d) {
                        i2d.a(eaaVar);
                        return h2dVar;
                    }
                    synchronized (i2dVar.a) {
                        autoCloseable = (AutoCloseable) i2dVar.b.put("androidx.lifecycle.savedstate.vm.tag", eaaVar);
                    }
                    i2d.a(autoCloseable);
                    return h2dVar;
                }
                nhc.i("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                wzb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        wzb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final h2d q(xl2 xl2Var, b63 b63Var) {
        return cyb.a(this, xl2Var, b63Var);
    }
}
