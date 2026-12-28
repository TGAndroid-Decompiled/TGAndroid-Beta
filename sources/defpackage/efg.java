package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class efg {
    public static final k1i a = new k1i((byte) 26);
    public static final k4i b = new k4i((byte) 26);
    public static final g8h c = new Object();

    public static final t1a a(z33 z33Var) {
        v1a v1aVar;
        Bundle bundle;
        z33Var.getClass();
        a2a a2aVar = (a2a) z33Var.b(a);
        if (a2aVar != null) {
            ref refVar = (ref) z33Var.b(b);
            if (refVar != null) {
                Bundle bundle2 = (Bundle) z33Var.b(c);
                String str = (String) z33Var.b(q7i.e);
                if (str != null) {
                    z1a d = a2aVar.g().d();
                    if (d instanceof v1a) {
                        v1aVar = (v1a) d;
                    } else {
                        v1aVar = null;
                    }
                    if (v1aVar != null) {
                        LinkedHashMap linkedHashMap = c(refVar).b;
                        t1a t1aVar = (t1a) linkedHashMap.get(str);
                        if (t1aVar == null) {
                            Class[] clsArr = t1a.f;
                            v1aVar.a();
                            Bundle bundle3 = v1aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = v1aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = v1aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                v1aVar.c = null;
                            }
                            t1a a2 = bxh.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return t1aVar;
                    }
                    vce.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                ji6.l("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            ji6.l("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        ji6.l("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(a2a a2aVar) {
        u96 u96Var = a2aVar.m().b;
        if (u96Var != u96.b && u96Var != u96.c) {
            ji6.l("Failed requirement.");
        } else if (a2aVar.g().d() == null) {
            v1a v1aVar = new v1a(a2aVar.g(), (ref) a2aVar);
            a2aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", v1aVar);
            a2aVar.m().a(new he9(v1aVar, (byte) 2));
        }
    }

    public static final w1a c(ref refVar) {
        z33 z33Var;
        q7i q7iVar = new q7i((byte) 26);
        qef f = refVar.f();
        if (refVar instanceof dl5) {
            z33Var = ((dl5) refVar).d();
        } else {
            z33Var = x33.b;
        }
        f.getClass();
        z33Var.getClass();
        return (w1a) new wa7(f, q7iVar, z33Var).D(xg9.a(w1a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
