package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class csd {
    public static final en7 a = new en7((byte) 25);
    public static final kle b = new Object();
    public static final xl5 c = new xl5((byte) 25);

    public static final i2a a(x43 x43Var) {
        k2a k2aVar;
        Bundle bundle;
        x43Var.getClass();
        p2a p2aVar = (p2a) x43Var.b(a);
        if (p2aVar != null) {
            trc trcVar = (trc) x43Var.b(b);
            if (trcVar != null) {
                Bundle bundle2 = (Bundle) x43Var.b(c);
                String str = (String) x43Var.b(oef.e);
                if (str != null) {
                    o2a d = p2aVar.g().d();
                    if (d instanceof k2a) {
                        k2aVar = (k2a) d;
                    } else {
                        k2aVar = null;
                    }
                    if (k2aVar != null) {
                        LinkedHashMap linkedHashMap = c(trcVar).b;
                        i2a i2aVar = (i2a) linkedHashMap.get(str);
                        if (i2aVar == null) {
                            Class[] clsArr = i2a.f;
                            k2aVar.a();
                            Bundle bundle3 = k2aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = k2aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = k2aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                k2aVar.c = null;
                            }
                            i2a a2 = g9f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return i2aVar;
                    }
                    irb.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                ei6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            ei6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        ei6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(p2a p2aVar) {
        m96 m96Var = p2aVar.m().b;
        if (m96Var != m96.b && m96Var != m96.c) {
            ei6.j("Failed requirement.");
        } else if (p2aVar.g().d() == null) {
            k2a k2aVar = new k2a(p2aVar.g(), (trc) p2aVar);
            p2aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", k2aVar);
            p2aVar.m().a(new we9(k2aVar, (byte) 2));
        }
    }

    public static final l2a c(trc trcVar) {
        x43 x43Var;
        oef oefVar = new oef((byte) 25);
        src f = trcVar.f();
        if (trcVar instanceof wk5) {
            x43Var = ((wk5) trcVar).d();
        } else {
            x43Var = v43.b;
        }
        f.getClass();
        x43Var.getClass();
        return (l2a) new ym9(f, oefVar, x43Var).t(oh9.a(l2a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
