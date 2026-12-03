package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class gz9 implements snc {
    public final Application a;
    public final rnc b;
    public final Bundle c;
    public final y66 d;
    public final bp e;

    public gz9(Application application, fz9 fz9Var, Bundle bundle) {
        rnc rncVar;
        this.e = fz9Var.g();
        this.d = fz9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            rncVar = rnc.H;
            if (rncVar == null) {
                rncVar = new rnc(application);
                rnc.H = rncVar;
            }
        } else {
            rncVar = new rnc(null);
        }
        this.b = rncVar;
    }

    @Override
    public final pnc c(Class cls, c43 c43Var) {
        Constructor a;
        pnc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        c43Var.getClass();
        String str = (String) c43Var.b(qaf.e);
        if (str != null) {
            if (c43Var.b(eod.a) != null && c43Var.b(eod.b) != null) {
                Application application2 = (Application) c43Var.b(rnc.I);
                boolean isAssignableFrom = ql.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = hz9.a(cls, hz9.a);
                } else {
                    a2 = hz9.a(cls, hz9.b);
                }
                if (a2 == null) {
                    return this.b.c(cls, c43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return hz9.b(cls, a2, application2, eod.a(c43Var));
                }
                return hz9.b(cls, a2, eod.a(c43Var));
            } else if (this.d != null) {
                y66 y66Var = this.d;
                if (y66Var != null) {
                    boolean isAssignableFrom2 = ql.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = hz9.a(cls, hz9.a);
                    } else {
                        a = hz9.a(cls, hz9.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.j(cls);
                        }
                        lj5 lj5Var = lj5.F;
                        if (lj5Var == null) {
                            lj5Var = new lj5((byte) 29);
                            lj5.F = lj5Var;
                        }
                        return lj5Var.j(cls);
                    }
                    bp bpVar = this.e;
                    bpVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = bpVar.c(str);
                    Class[] clsArr = yy9.f;
                    yy9 a3 = c5f.a(c, bundle);
                    zy9 zy9Var = new zy9(str, a3);
                    zy9Var.a(bpVar, y66Var);
                    x66 x66Var = ((i76) y66Var).b;
                    if (x66Var != x66.b && x66Var.compareTo(x66.d) < 0) {
                        y66Var.a(new be3(y66Var, bpVar, (byte) 1));
                    } else {
                        bpVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = hz9.b(cls, a, application, a3);
                    } else {
                        b = hz9.b(cls, a, a3);
                    }
                    pnc pncVar = b;
                    pncVar.getClass();
                    qnc qncVar = pncVar.a;
                    if (qncVar.d) {
                        qnc.a(zy9Var);
                        return pncVar;
                    }
                    synchronized (qncVar.a) {
                        autoCloseable = (AutoCloseable) qncVar.b.put("androidx.lifecycle.savedstate.vm.tag", zy9Var);
                    }
                    qnc.a(autoCloseable);
                    return pncVar;
                }
                rkc.e("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                knb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        knb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final pnc f(ak2 ak2Var, c43 c43Var) {
        return zzb.a(this, ak2Var, c43Var);
    }
}
