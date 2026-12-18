package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class a3e {
    public static final uq5 a = new Object();
    public static final bt7 b = new Object();
    public static final en2 c = new en2((byte) 26);

    public static final daa a(b63 b63Var) {
        faa faaVar;
        Bundle bundle;
        b63Var.getClass();
        kaa kaaVar = (kaa) b63Var.b(a);
        if (kaaVar != null) {
            n2d n2dVar = (n2d) b63Var.b(b);
            if (n2dVar != null) {
                Bundle bundle2 = (Bundle) b63Var.b(c);
                String str = (String) b63Var.b(pvf.e);
                if (str != null) {
                    jaa d = kaaVar.g().d();
                    if (d instanceof faa) {
                        faaVar = (faa) d;
                    } else {
                        faaVar = null;
                    }
                    if (faaVar != null) {
                        LinkedHashMap linkedHashMap = c(n2dVar).b;
                        daa daaVar = (daa) linkedHashMap.get(str);
                        if (daaVar == null) {
                            Class[] clsArr = daa.f;
                            faaVar.a();
                            Bundle bundle3 = faaVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = faaVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = faaVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                faaVar.c = null;
                            }
                            daa a2 = lkf.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return daaVar;
                    }
                    wzb.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                nn6.k("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            nn6.k("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        nn6.k("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(kaa kaaVar) {
        ve6 ve6Var = kaaVar.m().b;
        if (ve6Var != ve6.b && ve6Var != ve6.c) {
            nn6.k("Failed requirement.");
        } else if (kaaVar.g().d() == null) {
            faa faaVar = new faa(kaaVar.g(), (n2d) kaaVar);
            kaaVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", faaVar);
            kaaVar.m().a(new xl9(faaVar, (byte) 2));
        }
    }

    public static final gaa c(n2d n2dVar) {
        b63 b63Var;
        ?? obj = new Object();
        m2d f = n2dVar.f();
        if (n2dVar instanceof tp5) {
            b63Var = ((tp5) n2dVar).d();
        } else {
            b63Var = z53.b;
        }
        f.getClass();
        b63Var.getClass();
        return (gaa) new e29(f, (k2d) obj, b63Var).L(po9.a(gaa.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
