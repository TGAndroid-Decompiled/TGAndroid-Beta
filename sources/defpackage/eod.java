package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class eod {
    public static final wk7 a = new wk7((byte) 25);
    public static final khe b = new Object();
    public static final jj5 c = new jj5((byte) 25);

    public static final xy9 a(b43 b43Var) {
        zy9 zy9Var;
        Bundle bundle;
        b43Var.getClass();
        ez9 ez9Var = (ez9) b43Var.b(a);
        if (ez9Var != null) {
            tnc tncVar = (tnc) b43Var.b(b);
            if (tncVar != null) {
                Bundle bundle2 = (Bundle) b43Var.b(c);
                String str = (String) b43Var.b(qaf.e);
                if (str != null) {
                    dz9 d = ez9Var.g().d();
                    if (d instanceof zy9) {
                        zy9Var = (zy9) d;
                    } else {
                        zy9Var = null;
                    }
                    if (zy9Var != null) {
                        LinkedHashMap linkedHashMap = c(tncVar).b;
                        xy9 xy9Var = (xy9) linkedHashMap.get(str);
                        if (xy9Var == null) {
                            Class[] clsArr = xy9.f;
                            zy9Var.a();
                            Bundle bundle3 = zy9Var.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = zy9Var.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = zy9Var.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                zy9Var.c = null;
                            }
                            xy9 a2 = c5f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return xy9Var;
                    }
                    jnb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                nf6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            nf6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        nf6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(ez9 ez9Var) {
        v66 v66Var = ez9Var.m().b;
        if (v66Var != v66.b && v66Var != v66.c) {
            nf6.i("Failed requirement.");
        } else if (ez9Var.g().d() == null) {
            zy9 zy9Var = new zy9(ez9Var.g(), (tnc) ez9Var);
            ez9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", zy9Var);
            ez9Var.m().a(new hb9(zy9Var, (byte) 2));
        }
    }

    public static final az9 c(tnc tncVar) {
        b43 b43Var;
        qaf qafVar = new qaf((byte) 25);
        snc f = tncVar.f();
        if (tncVar instanceof ii5) {
            b43Var = ((ii5) tncVar).d();
        } else {
            b43Var = z33.b;
        }
        f.getClass();
        b43Var.getClass();
        return (az9) new xs9(f, qafVar, b43Var).t(be9.a(az9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
