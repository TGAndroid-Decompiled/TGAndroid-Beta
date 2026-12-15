package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class msd {
    public static final hn7 a = new hn7((byte) 25);
    public static final ule b = new Object();
    public static final zl5 c = new zl5((byte) 25);

    public static final l2a a(x43 x43Var) {
        n2a n2aVar;
        Bundle bundle;
        x43Var.getClass();
        s2a s2aVar = (s2a) x43Var.b(a);
        if (s2aVar != null) {
            bsc bscVar = (bsc) x43Var.b(b);
            if (bscVar != null) {
                Bundle bundle2 = (Bundle) x43Var.b(c);
                String str = (String) x43Var.b(yef.e);
                if (str != null) {
                    r2a d = s2aVar.g().d();
                    if (d instanceof n2a) {
                        n2aVar = (n2a) d;
                    } else {
                        n2aVar = null;
                    }
                    if (n2aVar != null) {
                        LinkedHashMap linkedHashMap = c(bscVar).b;
                        l2a l2aVar = (l2a) linkedHashMap.get(str);
                        if (l2aVar == null) {
                            Class[] clsArr = l2a.f;
                            n2aVar.a();
                            Bundle bundle3 = n2aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = n2aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = n2aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                n2aVar.c = null;
                            }
                            l2a a2 = q9f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return l2aVar;
                    }
                    prb.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                gi6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            gi6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        gi6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(s2a s2aVar) {
        o96 o96Var = s2aVar.m().b;
        if (o96Var != o96.b && o96Var != o96.c) {
            gi6.j("Failed requirement.");
        } else if (s2aVar.g().d() == null) {
            n2a n2aVar = new n2a(s2aVar.g(), (bsc) s2aVar);
            s2aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", n2aVar);
            s2aVar.m().a(new ze9(n2aVar, (byte) 2));
        }
    }

    public static final o2a c(bsc bscVar) {
        x43 x43Var;
        yef yefVar = new yef((byte) 25);
        asc f = bscVar.f();
        if (bscVar instanceof yk5) {
            x43Var = ((yk5) bscVar).d();
        } else {
            x43Var = v43.b;
        }
        f.getClass();
        x43Var.getClass();
        return (o2a) new bn9(f, yefVar, x43Var).t(rh9.a(o2a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
