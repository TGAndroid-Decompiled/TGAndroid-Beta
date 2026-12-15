package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class qsd {
    public static final kn7 a = new kn7((byte) 25);
    public static final yle b = new Object();
    public static final cm5 c = new cm5((byte) 25);

    public static final o2a a(x43 x43Var) {
        q2a q2aVar;
        Bundle bundle;
        x43Var.getClass();
        v2a v2aVar = (v2a) x43Var.b(a);
        if (v2aVar != null) {
            fsc fscVar = (fsc) x43Var.b(b);
            if (fscVar != null) {
                Bundle bundle2 = (Bundle) x43Var.b(c);
                String str = (String) x43Var.b(cff.e);
                if (str != null) {
                    u2a d = v2aVar.g().d();
                    if (d instanceof q2a) {
                        q2aVar = (q2a) d;
                    } else {
                        q2aVar = null;
                    }
                    if (q2aVar != null) {
                        LinkedHashMap linkedHashMap = c(fscVar).b;
                        o2a o2aVar = (o2a) linkedHashMap.get(str);
                        if (o2aVar == null) {
                            Class[] clsArr = o2a.f;
                            q2aVar.a();
                            Bundle bundle3 = q2aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = q2aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = q2aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                q2aVar.c = null;
                            }
                            o2a a2 = u9f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return o2aVar;
                    }
                    vrb.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                ji6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            ji6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        ji6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(v2a v2aVar) {
        r96 r96Var = v2aVar.m().b;
        if (r96Var != r96.b && r96Var != r96.c) {
            ji6.j("Failed requirement.");
        } else if (v2aVar.g().d() == null) {
            q2a q2aVar = new q2a(v2aVar.g(), (fsc) v2aVar);
            v2aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", q2aVar);
            v2aVar.m().a(new cf9(q2aVar, (byte) 2));
        }
    }

    public static final r2a c(fsc fscVar) {
        x43 x43Var;
        cff cffVar = new cff((byte) 25);
        esc f = fscVar.f();
        if (fscVar instanceof bl5) {
            x43Var = ((bl5) fscVar).d();
        } else {
            x43Var = v43.b;
        }
        f.getClass();
        x43Var.getClass();
        return (r2a) new en9(f, cffVar, x43Var).t(uh9.a(r2a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
