package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class b2a implements oef {
    public final Application a;
    public final nef b;
    public final Bundle c;
    public final v96 d;
    public final aq e;

    public b2a(Application application, a2a a2aVar, Bundle bundle) {
        nef nefVar;
        this.e = a2aVar.g();
        this.d = a2aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            nefVar = nef.d;
            if (nefVar == null) {
                nefVar = new nef(application);
                nef.d = nefVar;
            }
        } else {
            nefVar = new nef(null);
        }
        this.b = nefVar;
    }

    @Override
    public final kef L0(Class cls, z33 z33Var) {
        Constructor a;
        kef b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        z33Var.getClass();
        String str = (String) z33Var.b(q7i.e);
        if (str != null) {
            if (z33Var.b(efg.a) != null && z33Var.b(efg.b) != null) {
                Application application2 = (Application) z33Var.b(nef.e);
                boolean isAssignableFrom = om.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = c2a.a(cls, c2a.a);
                } else {
                    a2 = c2a.a(cls, c2a.b);
                }
                if (a2 == null) {
                    return this.b.L0(cls, z33Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return c2a.b(cls, a2, application2, efg.a(z33Var));
                }
                return c2a.b(cls, a2, efg.a(z33Var));
            } else if (this.d != null) {
                v96 v96Var = this.d;
                if (v96Var != null) {
                    boolean isAssignableFrom2 = om.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = c2a.a(cls, c2a.a);
                    } else {
                        a = c2a.a(cls, c2a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.a(cls);
                        }
                        pef pefVar = pef.b;
                        if (pefVar == null) {
                            pefVar = new pef((byte) 0);
                            pef.b = pefVar;
                        }
                        return pefVar.a(cls);
                    }
                    aq aqVar = this.e;
                    aqVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = aqVar.c(str);
                    Class[] clsArr = t1a.f;
                    t1a a3 = bxh.a(c, bundle);
                    u1a u1aVar = new u1a(str, a3);
                    u1aVar.a(aqVar, v96Var);
                    u96 u96Var = ((fa6) v96Var).b;
                    if (u96Var != u96.b && u96Var.compareTo(u96.d) < 0) {
                        v96Var.a(new se3(v96Var, aqVar, (byte) 1));
                    } else {
                        aqVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = c2a.b(cls, a, application, a3);
                    } else {
                        b = c2a.b(cls, a, a3);
                    }
                    kef kefVar = b;
                    kefVar.getClass();
                    lef lefVar = kefVar.a;
                    if (lefVar.d) {
                        lef.a(u1aVar);
                        return kefVar;
                    }
                    synchronized (lefVar.a) {
                        autoCloseable = (AutoCloseable) lefVar.b.put("androidx.lifecycle.savedstate.vm.tag", u1aVar);
                    }
                    lef.a(autoCloseable);
                    return kefVar;
                }
                qwf.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                vce.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        vce.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final kef q1(ek2 ek2Var, z33 z33Var) {
        return emb.a(this, ek2Var, z33Var);
    }
}
