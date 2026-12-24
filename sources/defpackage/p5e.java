package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class p5e {
    public static final bs5 a = new Object();
    public static final nu7 b = new Object();
    public static final ho2 c = new ho2((byte) 26);

    public static final rba a(f73 f73Var) {
        tba tbaVar;
        Bundle bundle;
        f73Var.getClass();
        yba ybaVar = (yba) f73Var.b(a);
        if (ybaVar != null) {
            x4d x4dVar = (x4d) f73Var.b(b);
            if (x4dVar != null) {
                Bundle bundle2 = (Bundle) f73Var.b(c);
                String str = (String) f73Var.b(cyf.e);
                if (str != null) {
                    xba d = ybaVar.g().d();
                    if (d instanceof tba) {
                        tbaVar = (tba) d;
                    } else {
                        tbaVar = null;
                    }
                    if (tbaVar != null) {
                        LinkedHashMap linkedHashMap = c(x4dVar).b;
                        rba rbaVar = (rba) linkedHashMap.get(str);
                        if (rbaVar == null) {
                            Class[] clsArr = rba.f;
                            tbaVar.a();
                            Bundle bundle3 = tbaVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = tbaVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = tbaVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                tbaVar.c = null;
                            }
                            rba a2 = ymf.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return rbaVar;
                    }
                    w5c.h("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                wo6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            wo6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        wo6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(yba ybaVar) {
        eg6 eg6Var = ybaVar.m().b;
        if (eg6Var != eg6.b && eg6Var != eg6.c) {
            wo6.j("Failed requirement.");
        } else if (ybaVar.g().d() == null) {
            tba tbaVar = new tba(ybaVar.g(), (x4d) ybaVar);
            ybaVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", tbaVar);
            ybaVar.m().a(new rn9(tbaVar, (byte) 2));
        }
    }

    public static final uba c(x4d x4dVar) {
        f73 f73Var;
        ?? obj = new Object();
        w4d f = x4dVar.f();
        if (x4dVar instanceof ar5) {
            f73Var = ((ar5) x4dVar).d();
        } else {
            f73Var = d73.b;
        }
        f.getClass();
        f73Var.getClass();
        return (uba) new xh8(f, (u4d) obj, f73Var).O(iq9.a(uba.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
