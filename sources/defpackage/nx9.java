package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class nx9 implements plc {
    public final Application a;
    public final olc b;
    public final Bundle c;
    public final f56 d;
    public final oo e;

    public nx9(Application application, mx9 mx9Var, Bundle bundle) {
        olc olcVar;
        this.e = mx9Var.g();
        this.d = mx9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            olcVar = olc.H;
            if (olcVar == null) {
                olcVar = new olc(application);
                olc.H = olcVar;
            }
        } else {
            olcVar = new olc(null);
        }
        this.b = olcVar;
    }

    @Override
    public final mlc f(Class cls, o23 o23Var) {
        Constructor a;
        mlc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        o23Var.getClass();
        String str = (String) o23Var.b(o8f.e);
        if (str != null) {
            if (o23Var.b(amd.a) != null && o23Var.b(amd.b) != null) {
                Application application2 = (Application) o23Var.b(olc.I);
                boolean isAssignableFrom = il.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = ox9.a(cls, ox9.a);
                } else {
                    a2 = ox9.a(cls, ox9.b);
                }
                if (a2 == null) {
                    return this.b.f(cls, o23Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return ox9.b(cls, a2, application2, amd.a(o23Var));
                }
                return ox9.b(cls, a2, amd.a(o23Var));
            } else if (this.d != null) {
                f56 f56Var = this.d;
                if (f56Var != null) {
                    boolean isAssignableFrom2 = il.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = ox9.a(cls, ox9.a);
                    } else {
                        a = ox9.a(cls, ox9.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.g(cls);
                        }
                        sh5 sh5Var = sh5.F;
                        if (sh5Var == null) {
                            sh5Var = new sh5((byte) 29);
                            sh5.F = sh5Var;
                        }
                        return sh5Var.g(cls);
                    }
                    oo ooVar = this.e;
                    ooVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = ooVar.c(str);
                    Class[] clsArr = fx9.f;
                    fx9 a3 = z2f.a(c, bundle);
                    gx9 gx9Var = new gx9(str, a3);
                    gx9Var.a(ooVar, f56Var);
                    e56 e56Var = ((p56) f56Var).b;
                    if (e56Var != e56.b && e56Var.compareTo(e56.d) < 0) {
                        f56Var.a(new nc3(f56Var, ooVar, (byte) 1));
                    } else {
                        ooVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = ox9.b(cls, a, application, a3);
                    } else {
                        b = ox9.b(cls, a, a3);
                    }
                    mlc mlcVar = b;
                    mlcVar.getClass();
                    nlc nlcVar = mlcVar.a;
                    if (nlcVar.d) {
                        nlc.a(gx9Var);
                        return mlcVar;
                    }
                    synchronized (nlcVar.a) {
                        autoCloseable = (AutoCloseable) nlcVar.b.put("androidx.lifecycle.savedstate.vm.tag", gx9Var);
                    }
                    nlc.a(autoCloseable);
                    return mlcVar;
                }
                fhc.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                llb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        llb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final mlc j(ti2 ti2Var, o23 o23Var) {
        return irb.a(this, ti2Var, o23Var);
    }
}
