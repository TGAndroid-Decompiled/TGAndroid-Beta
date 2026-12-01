package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class bnd {
    public static final ck7 a = new ck7((byte) 25);
    public static final jge b = new Object();
    public static final pi5 c = new pi5((byte) 25);

    public static final ey9 a(i33 i33Var) {
        gy9 gy9Var;
        Bundle bundle;
        i33Var.getClass();
        ly9 ly9Var = (ly9) i33Var.b(a);
        if (ly9Var != null) {
            smc smcVar = (smc) i33Var.b(b);
            if (smcVar != null) {
                Bundle bundle2 = (Bundle) i33Var.b(c);
                String str = (String) i33Var.b(n9f.e);
                if (str != null) {
                    ky9 d = ly9Var.g().d();
                    if (d instanceof gy9) {
                        gy9Var = (gy9) d;
                    } else {
                        gy9Var = null;
                    }
                    if (gy9Var != null) {
                        LinkedHashMap linkedHashMap = c(smcVar).b;
                        ey9 ey9Var = (ey9) linkedHashMap.get(str);
                        if (ey9Var == null) {
                            Class[] clsArr = ey9.f;
                            gy9Var.a();
                            Bundle bundle3 = gy9Var.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = gy9Var.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = gy9Var.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                gy9Var.c = null;
                            }
                            ey9 a2 = b4f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return ey9Var;
                    }
                    nmb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                te6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            te6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        te6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(ly9 ly9Var) {
        b66 b66Var = ly9Var.m().b;
        if (b66Var != b66.b && b66Var != b66.c) {
            te6.j("Failed requirement.");
        } else if (ly9Var.g().d() == null) {
            gy9 gy9Var = new gy9(ly9Var.g(), (smc) ly9Var);
            ly9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", gy9Var);
            ly9Var.m().a(new ma9(gy9Var, (byte) 2));
        }
    }

    public static final hy9 c(smc smcVar) {
        i33 i33Var;
        n9f n9fVar = new n9f((byte) 25);
        rmc f = smcVar.f();
        if (smcVar instanceof oh5) {
            i33Var = ((oh5) smcVar).d();
        } else {
            i33Var = g33.b;
        }
        f.getClass();
        i33Var.getClass();
        return (hy9) new ds9(f, n9fVar, i33Var).p(id9.a(hy9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
