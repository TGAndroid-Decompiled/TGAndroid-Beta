package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class t2a implements zrc {
    public final Application a;
    public final yrc b;
    public final Bundle c;
    public final p96 d;
    public final op e;

    public t2a(Application application, s2a s2aVar, Bundle bundle) {
        yrc yrcVar;
        this.e = s2aVar.g();
        this.d = s2aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            yrcVar = yrc.H;
            if (yrcVar == null) {
                yrcVar = new yrc(application);
                yrc.H = yrcVar;
            }
        } else {
            yrcVar = new yrc(null);
        }
        this.b = yrcVar;
    }

    @Override
    public final wrc e(Class cls, x43 x43Var) {
        Constructor a;
        wrc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        x43Var.getClass();
        String str = (String) x43Var.b(yef.e);
        if (str != null) {
            if (x43Var.b(msd.a) != null && x43Var.b(msd.b) != null) {
                Application application2 = (Application) x43Var.b(yrc.I);
                boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = u2a.a(cls, u2a.a);
                } else {
                    a2 = u2a.a(cls, u2a.b);
                }
                if (a2 == null) {
                    return this.b.e(cls, x43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return u2a.b(cls, a2, application2, msd.a(x43Var));
                }
                return u2a.b(cls, a2, msd.a(x43Var));
            } else if (this.d != null) {
                p96 p96Var = this.d;
                if (p96Var != null) {
                    boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = u2a.a(cls, u2a.a);
                    } else {
                        a = u2a.a(cls, u2a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.g(cls);
                        }
                        zl5 zl5Var = zl5.F;
                        if (zl5Var == null) {
                            zl5Var = new zl5((byte) 29);
                            zl5.F = zl5Var;
                        }
                        return zl5Var.g(cls);
                    }
                    op opVar = this.e;
                    opVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = opVar.c(str);
                    Class[] clsArr = l2a.f;
                    l2a a3 = q9f.a(c, bundle);
                    m2a m2aVar = new m2a(str, a3);
                    m2aVar.a(opVar, p96Var);
                    o96 o96Var = ((z96) p96Var).b;
                    if (o96Var != o96.b && o96Var.compareTo(o96.d) < 0) {
                        p96Var.a(new xe3(p96Var, opVar, (byte) 1));
                    } else {
                        opVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = u2a.b(cls, a, application, a3);
                    } else {
                        b = u2a.b(cls, a, a3);
                    }
                    wrc wrcVar = b;
                    wrcVar.getClass();
                    xrc xrcVar = wrcVar.a;
                    if (xrcVar.d) {
                        xrc.a(m2aVar);
                        return wrcVar;
                    }
                    synchronized (xrcVar.a) {
                        autoCloseable = (AutoCloseable) xrcVar.b.put("androidx.lifecycle.savedstate.vm.tag", m2aVar);
                    }
                    xrc.a(autoCloseable);
                    return wrcVar;
                }
                nfc.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                prb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        prb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final wrc f(uk2 uk2Var, x43 x43Var) {
        return j4c.a(this, uk2Var, x43Var);
    }
}
