package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class my9 implements qmc {
    public final Application a;
    public final pmc b;
    public final Bundle c;
    public final c66 d;
    public final no e;

    public my9(Application application, ly9 ly9Var, Bundle bundle) {
        pmc pmcVar;
        this.e = ly9Var.g();
        this.d = ly9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            pmcVar = pmc.H;
            if (pmcVar == null) {
                pmcVar = new pmc(application);
                pmc.H = pmcVar;
            }
        } else {
            pmcVar = new pmc(null);
        }
        this.b = pmcVar;
    }

    @Override
    public final nmc c(Class cls, i33 i33Var) {
        Constructor a;
        nmc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        i33Var.getClass();
        String str = (String) i33Var.b(n9f.e);
        if (str != null) {
            if (i33Var.b(bnd.a) != null && i33Var.b(bnd.b) != null) {
                Application application2 = (Application) i33Var.b(pmc.I);
                boolean isAssignableFrom = hl.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = ny9.a(cls, ny9.a);
                } else {
                    a2 = ny9.a(cls, ny9.b);
                }
                if (a2 == null) {
                    return this.b.c(cls, i33Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return ny9.b(cls, a2, application2, bnd.a(i33Var));
                }
                return ny9.b(cls, a2, bnd.a(i33Var));
            } else if (this.d != null) {
                c66 c66Var = this.d;
                if (c66Var != null) {
                    boolean isAssignableFrom2 = hl.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = ny9.a(cls, ny9.a);
                    } else {
                        a = ny9.a(cls, ny9.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.i(cls);
                        }
                        pi5 pi5Var = pi5.F;
                        if (pi5Var == null) {
                            pi5Var = new pi5((byte) 29);
                            pi5.F = pi5Var;
                        }
                        return pi5Var.i(cls);
                    }
                    no noVar = this.e;
                    noVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = noVar.c(str);
                    Class[] clsArr = ey9.f;
                    ey9 a3 = b4f.a(c, bundle);
                    fy9 fy9Var = new fy9(str, a3);
                    fy9Var.a(noVar, c66Var);
                    b66 b66Var = ((m66) c66Var).b;
                    if (b66Var != b66.b && b66Var.compareTo(b66.d) < 0) {
                        c66Var.a(new hd3(c66Var, noVar, (byte) 1));
                    } else {
                        noVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = ny9.b(cls, a, application, a3);
                    } else {
                        b = ny9.b(cls, a, a3);
                    }
                    nmc nmcVar = b;
                    nmcVar.getClass();
                    omc omcVar = nmcVar.a;
                    if (omcVar.d) {
                        omc.a(fy9Var);
                        return nmcVar;
                    }
                    synchronized (omcVar.a) {
                        autoCloseable = (AutoCloseable) omcVar.b.put("androidx.lifecycle.savedstate.vm.tag", fy9Var);
                    }
                    omc.a(autoCloseable);
                    return nmcVar;
                }
                hic.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                nmb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        nmb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final nmc j(mj2 mj2Var, i33 i33Var) {
        return ksb.a(this, mj2Var, i33Var);
    }
}
