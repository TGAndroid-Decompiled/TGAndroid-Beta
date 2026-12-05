package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class n0a implements hpc {
    public final Application a;
    public final gpc b;
    public final Bundle c;
    public final h76 d;
    public final bp e;

    public n0a(Application application, m0a m0aVar, Bundle bundle) {
        gpc gpcVar;
        this.e = m0aVar.g();
        this.d = m0aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            gpcVar = gpc.H;
            if (gpcVar == null) {
                gpcVar = new gpc(application);
                gpc.H = gpcVar;
            }
        } else {
            gpcVar = new gpc(null);
        }
        this.b = gpcVar;
    }

    @Override
    public final epc c(Class cls, b43 b43Var) {
        Constructor a;
        epc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        b43Var.getClass();
        String str = (String) b43Var.b(fcf.e);
        if (str != null) {
            if (b43Var.b(upd.a) != null && b43Var.b(upd.b) != null) {
                Application application2 = (Application) b43Var.b(gpc.I);
                boolean isAssignableFrom = ql.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = o0a.a(cls, o0a.a);
                } else {
                    a2 = o0a.a(cls, o0a.b);
                }
                if (a2 == null) {
                    return this.b.c(cls, b43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return o0a.b(cls, a2, application2, upd.a(b43Var));
                }
                return o0a.b(cls, a2, upd.a(b43Var));
            } else if (this.d != null) {
                h76 h76Var = this.d;
                if (h76Var != null) {
                    boolean isAssignableFrom2 = ql.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = o0a.a(cls, o0a.a);
                    } else {
                        a = o0a.a(cls, o0a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.j(cls);
                        }
                        tj5 tj5Var = tj5.F;
                        if (tj5Var == null) {
                            tj5Var = new tj5((byte) 29);
                            tj5.F = tj5Var;
                        }
                        return tj5Var.j(cls);
                    }
                    bp bpVar = this.e;
                    bpVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = bpVar.c(str);
                    Class[] clsArr = f0a.f;
                    f0a a3 = v6f.a(c, bundle);
                    g0a g0aVar = new g0a(str, a3);
                    g0aVar.a(bpVar, h76Var);
                    g76 g76Var = ((r76) h76Var).b;
                    if (g76Var != g76.b && g76Var.compareTo(g76.d) < 0) {
                        h76Var.a(new ae3(h76Var, bpVar, (byte) 1));
                    } else {
                        bpVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = o0a.b(cls, a, application, a3);
                    } else {
                        b = o0a.b(cls, a, a3);
                    }
                    epc epcVar = b;
                    epcVar.getClass();
                    fpc fpcVar = epcVar.a;
                    if (fpcVar.d) {
                        fpc.a(g0aVar);
                        return epcVar;
                    }
                    synchronized (fpcVar.a) {
                        autoCloseable = (AutoCloseable) fpcVar.b.put("androidx.lifecycle.savedstate.vm.tag", g0aVar);
                    }
                    fpc.a(autoCloseable);
                    return epcVar;
                }
                ucc.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                xob.c("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        xob.c("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final epc f(zj2 zj2Var, b43 b43Var) {
        return wub.a(this, zj2Var, b43Var);
    }
}
