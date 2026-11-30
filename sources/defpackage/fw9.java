package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class fw9 implements hkc {
    public final Application a;
    public final gkc b;
    public final Bundle c;
    public final c46 d;
    public final oo e;

    public fw9(Application application, ew9 ew9Var, Bundle bundle) {
        gkc gkcVar;
        this.e = ew9Var.g();
        this.d = ew9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            gkcVar = gkc.H;
            if (gkcVar == null) {
                gkcVar = new gkc(application);
                gkc.H = gkcVar;
            }
        } else {
            gkcVar = new gkc(null);
        }
        this.b = gkcVar;
    }

    @Override
    public final ekc g(Class cls, n23 n23Var) {
        Constructor a;
        ekc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        n23Var.getClass();
        String str = (String) n23Var.b(w6f.e);
        if (str != null) {
            if (n23Var.b(ckd.a) != null && n23Var.b(ckd.b) != null) {
                Application application2 = (Application) n23Var.b(gkc.I);
                boolean isAssignableFrom = hl.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = gw9.a(cls, gw9.a);
                } else {
                    a2 = gw9.a(cls, gw9.b);
                }
                if (a2 == null) {
                    return this.b.g(cls, n23Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return gw9.b(cls, a2, application2, ckd.a(n23Var));
                }
                return gw9.b(cls, a2, ckd.a(n23Var));
            } else if (this.d != null) {
                c46 c46Var = this.d;
                if (c46Var != null) {
                    boolean isAssignableFrom2 = hl.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = gw9.a(cls, gw9.a);
                    } else {
                        a = gw9.a(cls, gw9.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.f(cls);
                        }
                        og5 og5Var = og5.F;
                        if (og5Var == null) {
                            og5Var = new og5((byte) 29);
                            og5.F = og5Var;
                        }
                        return og5Var.f(cls);
                    }
                    oo ooVar = this.e;
                    ooVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = ooVar.c(str);
                    Class[] clsArr = xv9.f;
                    xv9 a3 = f1f.a(c, bundle);
                    yv9 yv9Var = new yv9(str, a3);
                    yv9Var.a(ooVar, c46Var);
                    b46 b46Var = ((m46) c46Var).b;
                    if (b46Var != b46.b && b46Var.compareTo(b46.d) < 0) {
                        c46Var.a(new kc3(c46Var, ooVar, (byte) 1));
                    } else {
                        ooVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = gw9.b(cls, a, application, a3);
                    } else {
                        b = gw9.b(cls, a, a3);
                    }
                    ekc ekcVar = b;
                    ekcVar.getClass();
                    fkc fkcVar = ekcVar.a;
                    if (fkcVar.d) {
                        fkc.a(yv9Var);
                        return ekcVar;
                    }
                    synchronized (fkcVar.a) {
                        autoCloseable = (AutoCloseable) fkcVar.b.put("androidx.lifecycle.savedstate.vm.tag", yv9Var);
                    }
                    fkc.a(autoCloseable);
                    return ekcVar;
                }
                n1d.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                wtb.i("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        wtb.i("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final ekc j(si2 si2Var, n23 n23Var) {
        return mqb.a(this, si2Var, n23Var);
    }
}
