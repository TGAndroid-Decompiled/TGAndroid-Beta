package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class end {
    public static final dk7 a = new dk7((byte) 25);
    public static final mge b = new Object();
    public static final qi5 c = new qi5((byte) 25);

    public static final hy9 a(i33 i33Var) {
        jy9 jy9Var;
        Bundle bundle;
        i33Var.getClass();
        oy9 oy9Var = (oy9) i33Var.b(a);
        if (oy9Var != null) {
            vmc vmcVar = (vmc) i33Var.b(b);
            if (vmcVar != null) {
                Bundle bundle2 = (Bundle) i33Var.b(c);
                String str = (String) i33Var.b(q9f.e);
                if (str != null) {
                    ny9 d = oy9Var.g().d();
                    if (d instanceof jy9) {
                        jy9Var = (jy9) d;
                    } else {
                        jy9Var = null;
                    }
                    if (jy9Var != null) {
                        LinkedHashMap linkedHashMap = c(vmcVar).b;
                        hy9 hy9Var = (hy9) linkedHashMap.get(str);
                        if (hy9Var == null) {
                            Class[] clsArr = hy9.f;
                            jy9Var.a();
                            Bundle bundle3 = jy9Var.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = jy9Var.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = jy9Var.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                jy9Var.c = null;
                            }
                            hy9 a2 = e4f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return hy9Var;
                    }
                    qmb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                ue6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            ue6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        ue6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(oy9 oy9Var) {
        c66 c66Var = oy9Var.m().b;
        if (c66Var != c66.b && c66Var != c66.c) {
            ue6.j("Failed requirement.");
        } else if (oy9Var.g().d() == null) {
            jy9 jy9Var = new jy9(oy9Var.g(), (vmc) oy9Var);
            oy9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", jy9Var);
            oy9Var.m().a(new pa9(jy9Var, (byte) 2));
        }
    }

    public static final ky9 c(vmc vmcVar) {
        i33 i33Var;
        q9f q9fVar = new q9f((byte) 25);
        umc f = vmcVar.f();
        if (vmcVar instanceof ph5) {
            i33Var = ((ph5) vmcVar).d();
        } else {
            i33Var = g33.b;
        }
        f.getClass();
        i33Var.getClass();
        return (ky9) new gs9(f, q9fVar, i33Var).p(ld9.a(ky9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
