package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class gz9 implements snc {
    public final Application a;
    public final rnc b;
    public final Bundle c;
    public final x66 d;
    public final ap e;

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
    public final pnc c(Class cls, b43 b43Var) {
        Constructor a;
        pnc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        b43Var.getClass();
        String str = (String) b43Var.b(raf.e);
        if (str != null) {
            if (b43Var.b(fod.a) != null && b43Var.b(fod.b) != null) {
                Application application2 = (Application) b43Var.b(rnc.I);
                boolean isAssignableFrom = pl.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = hz9.a(cls, hz9.a);
                } else {
                    a2 = hz9.a(cls, hz9.b);
                }
                if (a2 == null) {
                    return this.b.c(cls, b43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return hz9.b(cls, a2, application2, fod.a(b43Var));
                }
                return hz9.b(cls, a2, fod.a(b43Var));
            } else if (this.d != null) {
                x66 x66Var = this.d;
                if (x66Var != null) {
                    boolean isAssignableFrom2 = pl.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = hz9.a(cls, hz9.a);
                    } else {
                        a = hz9.a(cls, hz9.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.j(cls);
                        }
                        kj5 kj5Var = kj5.F;
                        if (kj5Var == null) {
                            kj5Var = new kj5((byte) 29);
                            kj5.F = kj5Var;
                        }
                        return kj5Var.j(cls);
                    }
                    ap apVar = this.e;
                    apVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = apVar.c(str);
                    Class[] clsArr = yy9.f;
                    yy9 a3 = d5f.a(c, bundle);
                    zy9 zy9Var = new zy9(str, a3);
                    zy9Var.a(apVar, x66Var);
                    w66 w66Var = ((h76) x66Var).b;
                    if (w66Var != w66.b && w66Var.compareTo(w66.d) < 0) {
                        x66Var.a(new ae3(x66Var, apVar, (byte) 1));
                    } else {
                        apVar.g();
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
    public final pnc f(zj2 zj2Var, b43 b43Var) {
        return utb.a(this, zj2Var, b43Var);
    }
}
