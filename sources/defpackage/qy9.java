package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class qy9 implements xmc {
    public final Application a;
    public final wmc b;
    public final Bundle c;
    public final c66 d;
    public final no e;

    public qy9(Application application, py9 py9Var, Bundle bundle) {
        wmc wmcVar;
        this.e = py9Var.g();
        this.d = py9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            wmcVar = wmc.H;
            if (wmcVar == null) {
                wmcVar = new wmc(application);
                wmc.H = wmcVar;
            }
        } else {
            wmcVar = new wmc(null);
        }
        this.b = wmcVar;
    }

    @Override
    public final umc c(Class cls, i33 i33Var) {
        Constructor a;
        umc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        i33Var.getClass();
        String str = (String) i33Var.b(r9f.e);
        if (str != null) {
            if (i33Var.b(fnd.a) != null && i33Var.b(fnd.b) != null) {
                Application application2 = (Application) i33Var.b(wmc.I);
                boolean isAssignableFrom = hl.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = ry9.a(cls, ry9.a);
                } else {
                    a2 = ry9.a(cls, ry9.b);
                }
                if (a2 == null) {
                    return this.b.c(cls, i33Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return ry9.b(cls, a2, application2, fnd.a(i33Var));
                }
                return ry9.b(cls, a2, fnd.a(i33Var));
            } else if (this.d != null) {
                c66 c66Var = this.d;
                if (c66Var != null) {
                    boolean isAssignableFrom2 = hl.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = ry9.a(cls, ry9.a);
                    } else {
                        a = ry9.a(cls, ry9.b);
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
                    Class[] clsArr = iy9.f;
                    iy9 a3 = f4f.a(c, bundle);
                    jy9 jy9Var = new jy9(str, a3);
                    jy9Var.a(noVar, c66Var);
                    b66 b66Var = ((m66) c66Var).b;
                    if (b66Var != b66.b && b66Var.compareTo(b66.d) < 0) {
                        c66Var.a(new hd3(c66Var, noVar, (byte) 1));
                    } else {
                        noVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = ry9.b(cls, a, application, a3);
                    } else {
                        b = ry9.b(cls, a, a3);
                    }
                    umc umcVar = b;
                    umcVar.getClass();
                    vmc vmcVar = umcVar.a;
                    if (vmcVar.d) {
                        vmc.a(jy9Var);
                        return umcVar;
                    }
                    synchronized (vmcVar.a) {
                        autoCloseable = (AutoCloseable) vmcVar.b.put("androidx.lifecycle.savedstate.vm.tag", jy9Var);
                    }
                    vmc.a(autoCloseable);
                    return umcVar;
                }
                nic.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                rmb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        rmb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final umc j(mj2 mj2Var, i33 i33Var) {
        return psb.a(this, mj2Var, i33Var);
    }
}
