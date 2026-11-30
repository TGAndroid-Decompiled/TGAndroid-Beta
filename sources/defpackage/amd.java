package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class amd {
    public static final cj7 a = new cj7((byte) 25);
    public static final jfe b = new Object();
    public static final sh5 c = new sh5((byte) 25);

    public static final fx9 a(o23 o23Var) {
        hx9 hx9Var;
        Bundle bundle;
        o23Var.getClass();
        mx9 mx9Var = (mx9) o23Var.b(a);
        if (mx9Var != null) {
            rlc rlcVar = (rlc) o23Var.b(b);
            if (rlcVar != null) {
                Bundle bundle2 = (Bundle) o23Var.b(c);
                String str = (String) o23Var.b(o8f.e);
                if (str != null) {
                    lx9 d = mx9Var.g().d();
                    if (d instanceof hx9) {
                        hx9Var = (hx9) d;
                    } else {
                        hx9Var = null;
                    }
                    if (hx9Var != null) {
                        LinkedHashMap linkedHashMap = c(rlcVar).b;
                        fx9 fx9Var = (fx9) linkedHashMap.get(str);
                        if (fx9Var == null) {
                            Class[] clsArr = fx9.f;
                            hx9Var.a();
                            Bundle bundle3 = hx9Var.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = hx9Var.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = hx9Var.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                hx9Var.c = null;
                            }
                            fx9 a2 = z2f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return fx9Var;
                    }
                    llb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                wd6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            wd6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        wd6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(mx9 mx9Var) {
        e56 e56Var = mx9Var.m().b;
        if (e56Var != e56.b && e56Var != e56.c) {
            wd6.i("Failed requirement.");
        } else if (mx9Var.g().d() == null) {
            hx9 hx9Var = new hx9(mx9Var.g(), (rlc) mx9Var);
            mx9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", hx9Var);
            mx9Var.m().a(new n99(hx9Var, (byte) 2));
        }
    }

    public static final ix9 c(rlc rlcVar) {
        o23 o23Var;
        o8f o8fVar = new o8f((byte) 25);
        qlc f = rlcVar.f();
        if (rlcVar instanceof rg5) {
            o23Var = ((rg5) rlcVar).d();
        } else {
            o23Var = m23.b;
        }
        f.getClass();
        o23Var.getClass();
        return (ix9) new er9(f, o8fVar, o23Var).t(hc9.a(ix9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
