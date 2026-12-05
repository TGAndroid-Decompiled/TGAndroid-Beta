package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class upd {
    public static final il7 a = new il7((byte) 25);
    public static final aje b = new Object();
    public static final tj5 c = new tj5((byte) 25);

    public static final f0a a(b43 b43Var) {
        h0a h0aVar;
        Bundle bundle;
        b43Var.getClass();
        m0a m0aVar = (m0a) b43Var.b(a);
        if (m0aVar != null) {
            jpc jpcVar = (jpc) b43Var.b(b);
            if (jpcVar != null) {
                Bundle bundle2 = (Bundle) b43Var.b(c);
                String str = (String) b43Var.b(fcf.e);
                if (str != null) {
                    l0a d = m0aVar.g().d();
                    if (d instanceof h0a) {
                        h0aVar = (h0a) d;
                    } else {
                        h0aVar = null;
                    }
                    if (h0aVar != null) {
                        LinkedHashMap linkedHashMap = c(jpcVar).b;
                        f0a f0aVar = (f0a) linkedHashMap.get(str);
                        if (f0aVar == null) {
                            Class[] clsArr = f0a.f;
                            h0aVar.a();
                            Bundle bundle3 = h0aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = h0aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = h0aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                h0aVar.c = null;
                            }
                            f0a a2 = v6f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return f0aVar;
                    }
                    xob.c("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                zf6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            zf6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        zf6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(m0a m0aVar) {
        g76 g76Var = m0aVar.m().b;
        if (g76Var != g76.b && g76Var != g76.c) {
            zf6.i("Failed requirement.");
        } else if (m0aVar.g().d() == null) {
            h0a h0aVar = new h0a(m0aVar.g(), (jpc) m0aVar);
            m0aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", h0aVar);
            m0aVar.m().a(new qc9(h0aVar, (byte) 2));
        }
    }

    public static final i0a c(jpc jpcVar) {
        b43 b43Var;
        fcf fcfVar = new fcf((byte) 25);
        ipc f = jpcVar.f();
        if (jpcVar instanceof si5) {
            b43Var = ((si5) jpcVar).d();
        } else {
            b43Var = z33.b;
        }
        f.getClass();
        b43Var.getClass();
        return (i0a) new du9(f, fcfVar, b43Var).s(hf9.a(i0a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
