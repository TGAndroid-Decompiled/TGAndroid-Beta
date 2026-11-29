package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class pw9 implements tkc {
    public final Application a;
    public final skc b;
    public final Bundle c;
    public final x46 d;
    public final op e;

    public pw9(Application application, ow9 ow9Var, Bundle bundle) {
        skc skcVar;
        this.e = ow9Var.g();
        this.d = ow9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            skcVar = skc.H;
            if (skcVar == null) {
                skcVar = new skc(application);
                skc.H = skcVar;
            }
        } else {
            skcVar = new skc(null);
        }
        this.b = skcVar;
    }

    @Override
    public final qkc f(Class cls, k33 k33Var) {
        Constructor a;
        qkc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        k33Var.getClass();
        String str = (String) k33Var.b(i7f.e);
        if (str != null) {
            if (k33Var.b(tkd.a) != null && k33Var.b(tkd.b) != null) {
                Application application2 = (Application) k33Var.b(skc.I);
                boolean isAssignableFrom = im.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = qw9.a(cls, qw9.a);
                } else {
                    a2 = qw9.a(cls, qw9.b);
                }
                if (a2 == null) {
                    return this.b.f(cls, k33Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return qw9.b(cls, a2, application2, tkd.a(k33Var));
                }
                return qw9.b(cls, a2, tkd.a(k33Var));
            } else if (this.d != null) {
                x46 x46Var = this.d;
                if (x46Var != null) {
                    boolean isAssignableFrom2 = im.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = qw9.a(cls, qw9.a);
                    } else {
                        a = qw9.a(cls, qw9.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.j(cls);
                        }
                        jh5 jh5Var = jh5.F;
                        if (jh5Var == null) {
                            jh5Var = new jh5((byte) 29);
                            jh5.F = jh5Var;
                        }
                        return jh5Var.j(cls);
                    }
                    op opVar = this.e;
                    opVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = opVar.c(str);
                    Class[] clsArr = hw9.f;
                    hw9 a3 = r1f.a(c, bundle);
                    iw9 iw9Var = new iw9(str, a3);
                    iw9Var.a(opVar, x46Var);
                    w46 w46Var = ((h56) x46Var).b;
                    if (w46Var != w46.b && w46Var.compareTo(w46.d) < 0) {
                        x46Var.a(new jd3(x46Var, opVar, (byte) 1));
                    } else {
                        opVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = qw9.b(cls, a, application, a3);
                    } else {
                        b = qw9.b(cls, a, a3);
                    }
                    qkc qkcVar = b;
                    qkcVar.getClass();
                    rkc rkcVar = qkcVar.a;
                    if (rkcVar.d) {
                        rkc.a(iw9Var);
                        return qkcVar;
                    }
                    synchronized (rkcVar.a) {
                        autoCloseable = (AutoCloseable) rkcVar.b.put("androidx.lifecycle.savedstate.vm.tag", iw9Var);
                    }
                    rkc.a(autoCloseable);
                    return qkcVar;
                }
                xjc.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                okb.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        okb.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final qkc g(rj2 rj2Var, k33 k33Var) {
        return yqb.a(this, rj2Var, k33Var);
    }
}
