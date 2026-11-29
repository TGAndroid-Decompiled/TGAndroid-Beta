package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class tkd {
    public static final vi7 a = new vi7((byte) 25);
    public static final dee b = new Object();
    public static final jh5 c = new jh5((byte) 25);

    public static final hw9 a(k33 k33Var) {
        jw9 jw9Var;
        Bundle bundle;
        k33Var.getClass();
        ow9 ow9Var = (ow9) k33Var.b(a);
        if (ow9Var != null) {
            vkc vkcVar = (vkc) k33Var.b(b);
            if (vkcVar != null) {
                Bundle bundle2 = (Bundle) k33Var.b(c);
                String str = (String) k33Var.b(i7f.e);
                if (str != null) {
                    nw9 d = ow9Var.g().d();
                    if (d instanceof jw9) {
                        jw9Var = (jw9) d;
                    } else {
                        jw9Var = null;
                    }
                    if (jw9Var != null) {
                        LinkedHashMap linkedHashMap = c(vkcVar).b;
                        hw9 hw9Var = (hw9) linkedHashMap.get(str);
                        if (hw9Var == null) {
                            Class[] clsArr = hw9.f;
                            jw9Var.a();
                            Bundle bundle3 = jw9Var.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = jw9Var.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = jw9Var.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                jw9Var.c = null;
                            }
                            hw9 a2 = r1f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return hw9Var;
                    }
                    okb.g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                no5.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            no5.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        no5.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(ow9 ow9Var) {
        w46 w46Var = ow9Var.m().b;
        if (w46Var != w46.b && w46Var != w46.c) {
            no5.i("Failed requirement.");
        } else if (ow9Var.g().d() == null) {
            jw9 jw9Var = new jw9(ow9Var.g(), (vkc) ow9Var);
            ow9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", jw9Var);
            ow9Var.m().a(new o89(jw9Var, (byte) 2));
        }
    }

    public static final kw9 c(vkc vkcVar) {
        k33 k33Var;
        i7f i7fVar = new i7f((byte) 25);
        ukc f = vkcVar.f();
        if (vkcVar instanceof ig5) {
            k33Var = ((ig5) vkcVar).d();
        } else {
            k33Var = i33.b;
        }
        f.getClass();
        k33Var.getClass();
        return (kw9) new gq9(f, i7fVar, k33Var).t(kb9.a(kw9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
