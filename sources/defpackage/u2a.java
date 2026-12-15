package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class u2a implements bsc {
    public final Application a;
    public final asc b;
    public final Bundle c;
    public final q96 d;
    public final op e;

    public u2a(Application application, t2a t2aVar, Bundle bundle) {
        asc ascVar;
        this.e = t2aVar.g();
        this.d = t2aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            ascVar = asc.H;
            if (ascVar == null) {
                ascVar = new asc(application);
                asc.H = ascVar;
            }
        } else {
            ascVar = new asc(null);
        }
        this.b = ascVar;
    }

    @Override
    public final yrc e(Class cls, x43 x43Var) {
        Constructor a;
        yrc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        x43Var.getClass();
        String str = (String) x43Var.b(aff.e);
        if (str != null) {
            if (x43Var.b(osd.a) != null && x43Var.b(osd.b) != null) {
                Application application2 = (Application) x43Var.b(asc.I);
                boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = v2a.a(cls, v2a.a);
                } else {
                    a2 = v2a.a(cls, v2a.b);
                }
                if (a2 == null) {
                    return this.b.e(cls, x43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return v2a.b(cls, a2, application2, osd.a(x43Var));
                }
                return v2a.b(cls, a2, osd.a(x43Var));
            } else if (this.d != null) {
                q96 q96Var = this.d;
                if (q96Var != null) {
                    boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = v2a.a(cls, v2a.a);
                    } else {
                        a = v2a.a(cls, v2a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.g(cls);
                        }
                        am5 am5Var = am5.F;
                        if (am5Var == null) {
                            am5Var = new am5((byte) 29);
                            am5.F = am5Var;
                        }
                        return am5Var.g(cls);
                    }
                    op opVar = this.e;
                    opVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = opVar.c(str);
                    Class[] clsArr = m2a.f;
                    m2a a3 = s9f.a(c, bundle);
                    n2a n2aVar = new n2a(str, a3);
                    n2aVar.a(opVar, q96Var);
                    p96 p96Var = ((aa6) q96Var).b;
                    if (p96Var != p96.b && p96Var.compareTo(p96.d) < 0) {
                        q96Var.a(new xe3(q96Var, opVar, (byte) 1));
                    } else {
                        opVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = v2a.b(cls, a, application, a3);
                    } else {
                        b = v2a.b(cls, a, a3);
                    }
                    yrc yrcVar = b;
                    yrcVar.getClass();
                    zrc zrcVar = yrcVar.a;
                    if (zrcVar.d) {
                        zrc.a(n2aVar);
                        return yrcVar;
                    }
                    synchronized (zrcVar.a) {
                        autoCloseable = (AutoCloseable) zrcVar.b.put("androidx.lifecycle.savedstate.vm.tag", n2aVar);
                    }
                    zrc.a(autoCloseable);
                    return yrcVar;
                }
                pfc.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                trb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        trb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final yrc f(uk2 uk2Var, x43 x43Var) {
        return l4c.a(this, uk2Var, x43Var);
    }
}
