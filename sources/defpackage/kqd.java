package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class kqd {
    public static final hm7 a = new hm7((byte) 25);
    public static final rje b = new Object();
    public static final cl5 c = new cl5((byte) 25);

    public static final c1a a(k43 k43Var) {
        e1a e1aVar;
        Bundle bundle;
        k43Var.getClass();
        j1a j1aVar = (j1a) k43Var.b(a);
        if (j1aVar != null) {
            aqc aqcVar = (aqc) k43Var.b(b);
            if (aqcVar != null) {
                Bundle bundle2 = (Bundle) k43Var.b(c);
                String str = (String) k43Var.b(wcf.e);
                if (str != null) {
                    i1a d = j1aVar.g().d();
                    if (d instanceof e1a) {
                        e1aVar = (e1a) d;
                    } else {
                        e1aVar = null;
                    }
                    if (e1aVar != null) {
                        LinkedHashMap linkedHashMap = c(aqcVar).b;
                        c1a c1aVar = (c1a) linkedHashMap.get(str);
                        if (c1aVar == null) {
                            Class[] clsArr = c1a.f;
                            e1aVar.a();
                            Bundle bundle3 = e1aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = e1aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = e1aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                e1aVar.c = null;
                            }
                            c1a a2 = m7f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return c1aVar;
                    }
                    xpb.d("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                ih6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            ih6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        ih6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(j1a j1aVar) {
        q86 q86Var = j1aVar.m().b;
        if (q86Var != q86.b && q86Var != q86.c) {
            ih6.i("Failed requirement.");
        } else if (j1aVar.g().d() == null) {
            e1a e1aVar = new e1a(j1aVar.g(), (aqc) j1aVar);
            j1aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", e1aVar);
            j1aVar.m().a(new ud9(e1aVar, (byte) 2));
        }
    }

    public static final f1a c(aqc aqcVar) {
        k43 k43Var;
        wcf wcfVar = new wcf((byte) 25);
        zpc f = aqcVar.f();
        if (aqcVar instanceof bk5) {
            k43Var = ((bk5) aqcVar).d();
        } else {
            k43Var = i43.b;
        }
        f.getClass();
        k43Var.getClass();
        return (f1a) new op9(f, wcfVar, k43Var).r(mg9.a(f1a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
