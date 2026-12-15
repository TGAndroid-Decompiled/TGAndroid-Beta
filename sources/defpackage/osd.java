package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class osd {
    public static final in7 a = new in7((byte) 25);
    public static final wle b = new Object();
    public static final am5 c = new am5((byte) 25);

    public static final m2a a(x43 x43Var) {
        o2a o2aVar;
        Bundle bundle;
        x43Var.getClass();
        t2a t2aVar = (t2a) x43Var.b(a);
        if (t2aVar != null) {
            dsc dscVar = (dsc) x43Var.b(b);
            if (dscVar != null) {
                Bundle bundle2 = (Bundle) x43Var.b(c);
                String str = (String) x43Var.b(aff.e);
                if (str != null) {
                    s2a d = t2aVar.g().d();
                    if (d instanceof o2a) {
                        o2aVar = (o2a) d;
                    } else {
                        o2aVar = null;
                    }
                    if (o2aVar != null) {
                        LinkedHashMap linkedHashMap = c(dscVar).b;
                        m2a m2aVar = (m2a) linkedHashMap.get(str);
                        if (m2aVar == null) {
                            Class[] clsArr = m2a.f;
                            o2aVar.a();
                            Bundle bundle3 = o2aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = o2aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = o2aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                o2aVar.c = null;
                            }
                            m2a a2 = s9f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return m2aVar;
                    }
                    trb.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                hi6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            hi6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        hi6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(t2a t2aVar) {
        p96 p96Var = t2aVar.m().b;
        if (p96Var != p96.b && p96Var != p96.c) {
            hi6.j("Failed requirement.");
        } else if (t2aVar.g().d() == null) {
            o2a o2aVar = new o2a(t2aVar.g(), (dsc) t2aVar);
            t2aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", o2aVar);
            t2aVar.m().a(new af9(o2aVar, (byte) 2));
        }
    }

    public static final p2a c(dsc dscVar) {
        x43 x43Var;
        aff affVar = new aff((byte) 25);
        csc f = dscVar.f();
        if (dscVar instanceof zk5) {
            x43Var = ((zk5) dscVar).d();
        } else {
            x43Var = v43.b;
        }
        f.getClass();
        x43Var.getClass();
        return (p2a) new cn9(f, affVar, x43Var).t(sh9.a(p2a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
