package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class q4a implements kvc {
    public final Application a;
    public final jvc b;
    public final Bundle c;
    public final ea6 d;
    public final op e;

    public q4a(Application application, p4a p4aVar, Bundle bundle) {
        jvc jvcVar;
        this.e = p4aVar.g();
        this.d = p4aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            jvcVar = jvc.H;
            if (jvcVar == null) {
                jvcVar = new jvc(application);
                jvc.H = jvcVar;
            }
        } else {
            jvcVar = new jvc(null);
        }
        this.b = jvcVar;
    }

    @Override
    public final hvc f(Class cls, t43 t43Var) {
        Constructor a;
        hvc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        t43Var.getClass();
        String str = (String) t43Var.b(lif.e);
        if (str != null) {
            if (t43Var.b(yvd.a) != null && t43Var.b(yvd.b) != null) {
                Application application2 = (Application) t43Var.b(jvc.I);
                boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = r4a.a(cls, r4a.a);
                } else {
                    a2 = r4a.a(cls, r4a.b);
                }
                if (a2 == null) {
                    return this.b.f(cls, t43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return r4a.b(cls, a2, application2, yvd.a(t43Var));
                }
                return r4a.b(cls, a2, yvd.a(t43Var));
            } else if (this.d != null) {
                ea6 ea6Var = this.d;
                if (ea6Var != null) {
                    boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = r4a.a(cls, r4a.a);
                    } else {
                        a = r4a.a(cls, r4a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.e(cls);
                        }
                        nm5 nm5Var = nm5.F;
                        if (nm5Var == null) {
                            nm5Var = new nm5((byte) 29);
                            nm5.F = nm5Var;
                        }
                        return nm5Var.e(cls);
                    }
                    op opVar = this.e;
                    opVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = opVar.c(str);
                    Class[] clsArr = i4a.f;
                    i4a a3 = adf.a(c, bundle);
                    j4a j4aVar = new j4a(str, a3);
                    j4aVar.a(opVar, ea6Var);
                    da6 da6Var = ((oa6) ea6Var).b;
                    if (da6Var != da6.b && da6Var.compareTo(da6.d) < 0) {
                        ea6Var.a(new se3(ea6Var, opVar, (byte) 1));
                    } else {
                        opVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = r4a.b(cls, a, application, a3);
                    } else {
                        b = r4a.b(cls, a, a3);
                    }
                    hvc hvcVar = b;
                    hvcVar.getClass();
                    ivc ivcVar = hvcVar.a;
                    if (ivcVar.d) {
                        ivc.a(j4aVar);
                        return hvcVar;
                    }
                    synchronized (ivcVar.a) {
                        autoCloseable = (AutoCloseable) ivcVar.b.put("androidx.lifecycle.savedstate.vm.tag", j4aVar);
                    }
                    ivc.a(autoCloseable);
                    return hvcVar;
                }
                xhc.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                cub.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        cub.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final hvc g(uk2 uk2Var, t43 t43Var) {
        return m0c.a(this, uk2Var, t43Var);
    }
}
