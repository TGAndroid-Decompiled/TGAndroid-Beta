package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class fnd {
    public static final dk7 a = new dk7((byte) 25);
    public static final nge b = new Object();
    public static final pi5 c = new pi5((byte) 25);

    public static final iy9 a(i33 i33Var) {
        ky9 ky9Var;
        Bundle bundle;
        i33Var.getClass();
        py9 py9Var = (py9) i33Var.b(a);
        if (py9Var != null) {
            zmc zmcVar = (zmc) i33Var.b(b);
            if (zmcVar != null) {
                Bundle bundle2 = (Bundle) i33Var.b(c);
                String str = (String) i33Var.b(r9f.e);
                if (str != null) {
                    oy9 d = py9Var.g().d();
                    if (d instanceof ky9) {
                        ky9Var = (ky9) d;
                    } else {
                        ky9Var = null;
                    }
                    if (ky9Var != null) {
                        LinkedHashMap linkedHashMap = c(zmcVar).b;
                        iy9 iy9Var = (iy9) linkedHashMap.get(str);
                        if (iy9Var == null) {
                            Class[] clsArr = iy9.f;
                            ky9Var.a();
                            Bundle bundle3 = ky9Var.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = ky9Var.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = ky9Var.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                ky9Var.c = null;
                            }
                            iy9 a2 = f4f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return iy9Var;
                    }
                    rmb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                te6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            te6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        te6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(py9 py9Var) {
        b66 b66Var = py9Var.m().b;
        if (b66Var != b66.b && b66Var != b66.c) {
            te6.i("Failed requirement.");
        } else if (py9Var.g().d() == null) {
            ky9 ky9Var = new ky9(py9Var.g(), (zmc) py9Var);
            py9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", ky9Var);
            py9Var.m().a(new qa9(ky9Var, (byte) 2));
        }
    }

    public static final ly9 c(zmc zmcVar) {
        i33 i33Var;
        r9f r9fVar = new r9f((byte) 25);
        ymc f = zmcVar.f();
        if (zmcVar instanceof oh5) {
            i33Var = ((oh5) zmcVar).d();
        } else {
            i33Var = g33.b;
        }
        f.getClass();
        i33Var.getClass();
        return (ly9) new is9(f, r9fVar, i33Var).q(md9.a(ly9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
