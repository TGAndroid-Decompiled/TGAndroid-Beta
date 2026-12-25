package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class h4e {
    public static final xr5 a = new Object();
    public static final zt7 b = new Object();
    public static final fo2 c = new fo2((byte) 26);

    public static final raa a(d73 d73Var) {
        taa taaVar;
        Bundle bundle;
        d73Var.getClass();
        yaa yaaVar = (yaa) d73Var.b(a);
        if (yaaVar != null) {
            m3d m3dVar = (m3d) d73Var.b(b);
            if (m3dVar != null) {
                Bundle bundle2 = (Bundle) d73Var.b(c);
                String str = (String) d73Var.b(twf.e);
                if (str != null) {
                    xaa d = yaaVar.g().d();
                    if (d instanceof taa) {
                        taaVar = (taa) d;
                    } else {
                        taaVar = null;
                    }
                    if (taaVar != null) {
                        LinkedHashMap linkedHashMap = c(m3dVar).b;
                        raa raaVar = (raa) linkedHashMap.get(str);
                        if (raaVar == null) {
                            Class[] clsArr = raa.f;
                            taaVar.a();
                            Bundle bundle3 = taaVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = taaVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = taaVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                taaVar.c = null;
                            }
                            raa a2 = rlf.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return raaVar;
                    }
                    qac.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                to6.k("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            to6.k("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        to6.k("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(yaa yaaVar) {
        bg6 bg6Var = yaaVar.m().b;
        if (bg6Var != bg6.b && bg6Var != bg6.c) {
            to6.k("Failed requirement.");
        } else if (yaaVar.g().d() == null) {
            taa taaVar = new taa(yaaVar.g(), (m3d) yaaVar);
            yaaVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", taaVar);
            yaaVar.m().a(new rm9(taaVar, (byte) 2));
        }
    }

    public static final uaa c(m3d m3dVar) {
        d73 d73Var;
        ?? obj = new Object();
        l3d f = m3dVar.f();
        if (m3dVar instanceof wq5) {
            d73Var = ((wq5) m3dVar).d();
        } else {
            d73Var = b73.b;
        }
        f.getClass();
        d73Var.getClass();
        return (uaa) new xg8(f, (j3d) obj, d73Var).O(ip9.a(uaa.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
