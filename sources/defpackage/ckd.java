package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class ckd {
    public static final zh7 a = new zh7((byte) 25);
    public static final pde b = new Object();
    public static final og5 c = new og5((byte) 25);

    public static final xv9 a(n23 n23Var) {
        zv9 zv9Var;
        Bundle bundle;
        n23Var.getClass();
        ew9 ew9Var = (ew9) n23Var.b(a);
        if (ew9Var != null) {
            jkc jkcVar = (jkc) n23Var.b(b);
            if (jkcVar != null) {
                Bundle bundle2 = (Bundle) n23Var.b(c);
                String str = (String) n23Var.b(w6f.e);
                if (str != null) {
                    dw9 d = ew9Var.g().d();
                    if (d instanceof zv9) {
                        zv9Var = (zv9) d;
                    } else {
                        zv9Var = null;
                    }
                    if (zv9Var != null) {
                        LinkedHashMap linkedHashMap = c(jkcVar).b;
                        xv9 xv9Var = (xv9) linkedHashMap.get(str);
                        if (xv9Var == null) {
                            Class[] clsArr = xv9.f;
                            zv9Var.a();
                            Bundle bundle3 = zv9Var.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = zv9Var.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = zv9Var.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                zv9Var.c = null;
                            }
                            xv9 a2 = f1f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return xv9Var;
                    }
                    wtb.i("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                kr5.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            kr5.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        kr5.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(ew9 ew9Var) {
        b46 b46Var = ew9Var.m().b;
        if (b46Var != b46.b && b46Var != b46.c) {
            kr5.i("Failed requirement.");
        } else if (ew9Var.g().d() == null) {
            zv9 zv9Var = new zv9(ew9Var.g(), (jkc) ew9Var);
            ew9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", zv9Var);
            ew9Var.m().a(new h89(zv9Var, (byte) 2));
        }
    }

    public static final aw9 c(jkc jkcVar) {
        n23 n23Var;
        w6f w6fVar = new w6f((byte) 25);
        ikc f = jkcVar.f();
        if (jkcVar instanceof nf5) {
            n23Var = ((nf5) jkcVar).d();
        } else {
            n23Var = l23.b;
        }
        f.getClass();
        n23Var.getClass();
        return (aw9) new uq9(f, w6fVar, n23Var).t(ab9.a(aw9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
