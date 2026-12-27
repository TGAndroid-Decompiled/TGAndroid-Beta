package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class rba implements aoe {
    public final Application a;
    public final zne b;
    public final Bundle c;
    public final xf6 d;
    public final nq e;

    public rba(Application application, qba qbaVar, Bundle bundle) {
        zne zneVar;
        this.e = qbaVar.g();
        this.d = qbaVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            zneVar = zne.d;
            if (zneVar == null) {
                zneVar = new zne(application);
                zne.d = zneVar;
            }
        } else {
            zneVar = new zne(null);
        }
        this.b = zneVar;
    }

    @Override
    public final xne o(Class cls, x63 x63Var) {
        Constructor a;
        xne b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        x63Var.getClass();
        String str = (String) x63Var.b(ihh.e);
        if (str != null) {
            if (x63Var.b(xof.a) != null && x63Var.b(xof.b) != null) {
                Application application2 = (Application) x63Var.b(zne.e);
                boolean isAssignableFrom = bn.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = sba.a(cls, sba.a);
                } else {
                    a2 = sba.a(cls, sba.b);
                }
                if (a2 == null) {
                    return this.b.o(cls, x63Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return sba.b(cls, a2, application2, xof.a(x63Var));
                }
                return sba.b(cls, a2, xof.a(x63Var));
            } else if (this.d != null) {
                xf6 xf6Var = this.d;
                if (xf6Var != null) {
                    boolean isAssignableFrom2 = bn.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = sba.a(cls, sba.a);
                    } else {
                        a = sba.a(cls, sba.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.a(cls);
                        }
                        boe boeVar = boe.b;
                        if (boeVar == null) {
                            boeVar = new boe((byte) 0);
                            boe.b = boeVar;
                        }
                        return boeVar.a(cls);
                    }
                    nq nqVar = this.e;
                    nqVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = nqVar.c(str);
                    Class[] clsArr = jba.f;
                    jba a3 = j6h.a(c, bundle);
                    kba kbaVar = new kba(str, a3);
                    kbaVar.a(nqVar, xf6Var);
                    wf6 wf6Var = ((hg6) xf6Var).b;
                    if (wf6Var != wf6.b && wf6Var.compareTo(wf6.d) < 0) {
                        xf6Var.a(new nh3(xf6Var, nqVar, (byte) 1));
                    } else {
                        nqVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = sba.b(cls, a, application, a3);
                    } else {
                        b = sba.b(cls, a, a3);
                    }
                    xne xneVar = b;
                    xneVar.getClass();
                    yne yneVar = xneVar.a;
                    if (yneVar.d) {
                        yne.a(kbaVar);
                        return xneVar;
                    }
                    synchronized (yneVar.a) {
                        autoCloseable = (AutoCloseable) yneVar.b.put("androidx.lifecycle.savedstate.vm.tag", kbaVar);
                    }
                    yne.a(autoCloseable);
                    return xneVar;
                }
                y5f.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                dld.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        dld.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final xne s(sm2 sm2Var, x63 x63Var) {
        return ayb.a(this, sm2Var, x63Var);
    }
}
