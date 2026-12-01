package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class py9 implements tmc {
    public final Application a;
    public final smc b;
    public final Bundle c;
    public final d66 d;
    public final no e;

    public py9(Application application, oy9 oy9Var, Bundle bundle) {
        smc smcVar;
        this.e = oy9Var.g();
        this.d = oy9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            smcVar = smc.H;
            if (smcVar == null) {
                smcVar = new smc(application);
                smc.H = smcVar;
            }
        } else {
            smcVar = new smc(null);
        }
        this.b = smcVar;
    }

    @Override
    public final qmc c(Class cls, i33 i33Var) {
        Constructor a;
        qmc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        i33Var.getClass();
        String str = (String) i33Var.b(q9f.e);
        if (str != null) {
            if (i33Var.b(end.a) != null && i33Var.b(end.b) != null) {
                Application application2 = (Application) i33Var.b(smc.I);
                boolean isAssignableFrom = hl.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = qy9.a(cls, qy9.a);
                } else {
                    a2 = qy9.a(cls, qy9.b);
                }
                if (a2 == null) {
                    return this.b.c(cls, i33Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return qy9.b(cls, a2, application2, end.a(i33Var));
                }
                return qy9.b(cls, a2, end.a(i33Var));
            } else if (this.d != null) {
                d66 d66Var = this.d;
                if (d66Var != null) {
                    boolean isAssignableFrom2 = hl.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = qy9.a(cls, qy9.a);
                    } else {
                        a = qy9.a(cls, qy9.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.i(cls);
                        }
                        qi5 qi5Var = qi5.F;
                        if (qi5Var == null) {
                            qi5Var = new qi5((byte) 29);
                            qi5.F = qi5Var;
                        }
                        return qi5Var.i(cls);
                    }
                    no noVar = this.e;
                    noVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = noVar.c(str);
                    Class[] clsArr = hy9.f;
                    hy9 a3 = e4f.a(c, bundle);
                    iy9 iy9Var = new iy9(str, a3);
                    iy9Var.a(noVar, d66Var);
                    c66 c66Var = ((n66) d66Var).b;
                    if (c66Var != c66.b && c66Var.compareTo(c66.d) < 0) {
                        d66Var.a(new hd3(d66Var, noVar, (byte) 1));
                    } else {
                        noVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = qy9.b(cls, a, application, a3);
                    } else {
                        b = qy9.b(cls, a, a3);
                    }
                    qmc qmcVar = b;
                    qmcVar.getClass();
                    rmc rmcVar = qmcVar.a;
                    if (rmcVar.d) {
                        rmc.a(iy9Var);
                        return qmcVar;
                    }
                    synchronized (rmcVar.a) {
                        autoCloseable = (AutoCloseable) rmcVar.b.put("androidx.lifecycle.savedstate.vm.tag", iy9Var);
                    }
                    rmc.a(autoCloseable);
                    return qmcVar;
                }
                kic.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                qmb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        qmb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final qmc j(mj2 mj2Var, i33 i33Var) {
        return nsb.a(this, mj2Var, i33Var);
    }
}
