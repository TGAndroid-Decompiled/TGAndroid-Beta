package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class k1a implements ypc {
    public final Application a;
    public final xpc b;
    public final Bundle c;
    public final r86 d;
    public final np e;

    public k1a(Application application, j1a j1aVar, Bundle bundle) {
        xpc xpcVar;
        this.e = j1aVar.g();
        this.d = j1aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            xpcVar = xpc.H;
            if (xpcVar == null) {
                xpcVar = new xpc(application);
                xpc.H = xpcVar;
            }
        } else {
            xpcVar = new xpc(null);
        }
        this.b = xpcVar;
    }

    @Override
    public final vpc e(Class cls, k43 k43Var) {
        Constructor a;
        vpc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        k43Var.getClass();
        String str = (String) k43Var.b(wcf.e);
        if (str != null) {
            if (k43Var.b(kqd.a) != null && k43Var.b(kqd.b) != null) {
                Application application2 = (Application) k43Var.b(xpc.I);
                boolean isAssignableFrom = bm.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = l1a.a(cls, l1a.a);
                } else {
                    a2 = l1a.a(cls, l1a.b);
                }
                if (a2 == null) {
                    return this.b.e(cls, k43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return l1a.b(cls, a2, application2, kqd.a(k43Var));
                }
                return l1a.b(cls, a2, kqd.a(k43Var));
            } else if (this.d != null) {
                r86 r86Var = this.d;
                if (r86Var != null) {
                    boolean isAssignableFrom2 = bm.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = l1a.a(cls, l1a.a);
                    } else {
                        a = l1a.a(cls, l1a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.h(cls);
                        }
                        cl5 cl5Var = cl5.F;
                        if (cl5Var == null) {
                            cl5Var = new cl5((byte) 29);
                            cl5.F = cl5Var;
                        }
                        return cl5Var.h(cls);
                    }
                    np npVar = this.e;
                    npVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = npVar.c(str);
                    Class[] clsArr = c1a.f;
                    c1a a3 = m7f.a(c, bundle);
                    d1a d1aVar = new d1a(str, a3);
                    d1aVar.a(npVar, r86Var);
                    q86 q86Var = ((b96) r86Var).b;
                    if (q86Var != q86.b && q86Var.compareTo(q86.d) < 0) {
                        r86Var.a(new je3(r86Var, npVar, (byte) 1));
                    } else {
                        npVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = l1a.b(cls, a, application, a3);
                    } else {
                        b = l1a.b(cls, a, a3);
                    }
                    vpc vpcVar = b;
                    vpcVar.getClass();
                    wpc wpcVar = vpcVar.a;
                    if (wpcVar.d) {
                        wpc.a(d1aVar);
                        return vpcVar;
                    }
                    synchronized (wpcVar.a) {
                        autoCloseable = (AutoCloseable) wpcVar.b.put("androidx.lifecycle.savedstate.vm.tag", d1aVar);
                    }
                    wpc.a(autoCloseable);
                    return vpcVar;
                }
                odc.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                xpb.d("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        xpb.d("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final vpc i(ik2 ik2Var, k43 k43Var) {
        return gwb.a(this, ik2Var, k43Var);
    }
}
