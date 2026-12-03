package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class eod {
    public static final xk7 a = new xk7((byte) 25);
    public static final khe b = new Object();
    public static final lj5 c = new lj5((byte) 25);

    public static final yy9 a(c43 c43Var) {
        az9 az9Var;
        Bundle bundle;
        c43Var.getClass();
        fz9 fz9Var = (fz9) c43Var.b(a);
        if (fz9Var != null) {
            unc uncVar = (unc) c43Var.b(b);
            if (uncVar != null) {
                Bundle bundle2 = (Bundle) c43Var.b(c);
                String str = (String) c43Var.b(qaf.e);
                if (str != null) {
                    ez9 d = fz9Var.g().d();
                    if (d instanceof az9) {
                        az9Var = (az9) d;
                    } else {
                        az9Var = null;
                    }
                    if (az9Var != null) {
                        LinkedHashMap linkedHashMap = c(uncVar).b;
                        yy9 yy9Var = (yy9) linkedHashMap.get(str);
                        if (yy9Var == null) {
                            Class[] clsArr = yy9.f;
                            az9Var.a();
                            Bundle bundle3 = az9Var.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = az9Var.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = az9Var.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                az9Var.c = null;
                            }
                            yy9 a2 = c5f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return yy9Var;
                    }
                    knb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                pf6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            pf6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        pf6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(fz9 fz9Var) {
        x66 x66Var = fz9Var.m().b;
        if (x66Var != x66.b && x66Var != x66.c) {
            pf6.i("Failed requirement.");
        } else if (fz9Var.g().d() == null) {
            az9 az9Var = new az9(fz9Var.g(), (unc) fz9Var);
            fz9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", az9Var);
            fz9Var.m().a(new ib9(az9Var, (byte) 2));
        }
    }

    public static final bz9 c(unc uncVar) {
        c43 c43Var;
        qaf qafVar = new qaf((byte) 25);
        tnc f = uncVar.f();
        if (uncVar instanceof ki5) {
            c43Var = ((ki5) uncVar).d();
        } else {
            c43Var = a43.b;
        }
        f.getClass();
        c43Var.getClass();
        return (bz9) new ys9(f, qafVar, c43Var).t(ce9.a(bz9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
