package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class q2a implements rrc {
    public final Application a;
    public final qrc b;
    public final Bundle c;
    public final n96 d;
    public final op e;

    public q2a(Application application, p2a p2aVar, Bundle bundle) {
        qrc qrcVar;
        this.e = p2aVar.g();
        this.d = p2aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            qrcVar = qrc.H;
            if (qrcVar == null) {
                qrcVar = new qrc(application);
                qrc.H = qrcVar;
            }
        } else {
            qrcVar = new qrc(null);
        }
        this.b = qrcVar;
    }

    @Override
    public final orc e(Class cls, x43 x43Var) {
        Constructor a;
        orc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        x43Var.getClass();
        String str = (String) x43Var.b(oef.e);
        if (str != null) {
            if (x43Var.b(csd.a) != null && x43Var.b(csd.b) != null) {
                Application application2 = (Application) x43Var.b(qrc.I);
                boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = r2a.a(cls, r2a.a);
                } else {
                    a2 = r2a.a(cls, r2a.b);
                }
                if (a2 == null) {
                    return this.b.e(cls, x43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return r2a.b(cls, a2, application2, csd.a(x43Var));
                }
                return r2a.b(cls, a2, csd.a(x43Var));
            } else if (this.d != null) {
                n96 n96Var = this.d;
                if (n96Var != null) {
                    boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = r2a.a(cls, r2a.a);
                    } else {
                        a = r2a.a(cls, r2a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.g(cls);
                        }
                        xl5 xl5Var = xl5.F;
                        if (xl5Var == null) {
                            xl5Var = new xl5((byte) 29);
                            xl5.F = xl5Var;
                        }
                        return xl5Var.g(cls);
                    }
                    op opVar = this.e;
                    opVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = opVar.c(str);
                    Class[] clsArr = i2a.f;
                    i2a a3 = g9f.a(c, bundle);
                    j2a j2aVar = new j2a(str, a3);
                    j2aVar.a(opVar, n96Var);
                    m96 m96Var = ((x96) n96Var).b;
                    if (m96Var != m96.b && m96Var.compareTo(m96.d) < 0) {
                        n96Var.a(new xe3(n96Var, opVar, (byte) 1));
                    } else {
                        opVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = r2a.b(cls, a, application, a3);
                    } else {
                        b = r2a.b(cls, a, a3);
                    }
                    orc orcVar = b;
                    orcVar.getClass();
                    prc prcVar = orcVar.a;
                    if (prcVar.d) {
                        prc.a(j2aVar);
                        return orcVar;
                    }
                    synchronized (prcVar.a) {
                        autoCloseable = (AutoCloseable) prcVar.b.put("androidx.lifecycle.savedstate.vm.tag", j2aVar);
                    }
                    prc.a(autoCloseable);
                    return orcVar;
                }
                gfc.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                irb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        irb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final orc f(uk2 uk2Var, x43 x43Var) {
        return c4c.a(this, uk2Var, x43Var);
    }
}
