package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class pqg {
    public static final rfi a = new Object();
    public static final wii b = new wii((byte) 26);
    public static final qci c = new qci((byte) 26);

    public static final qx9 a(m23 m23Var) {
        sx9 sx9Var;
        Bundle bundle;
        m23Var.getClass();
        xx9 xx9Var = (xx9) m23Var.b(a);
        if (xx9Var != null) {
            sqf sqfVar = (sqf) m23Var.b(b);
            if (sqfVar != null) {
                Bundle bundle2 = (Bundle) m23Var.b(c);
                String str = (String) m23Var.b(wii.e);
                if (str != null) {
                    wx9 d = xx9Var.g().d();
                    if (d instanceof sx9) {
                        sx9Var = (sx9) d;
                    } else {
                        sx9Var = null;
                    }
                    if (sx9Var != null) {
                        LinkedHashMap linkedHashMap = c(sqfVar).b;
                        qx9 qx9Var = (qx9) linkedHashMap.get(str);
                        if (qx9Var == null) {
                            Class[] clsArr = qx9.f;
                            sx9Var.a();
                            Bundle bundle3 = sx9Var.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = sx9Var.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = sx9Var.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                sx9Var.c = null;
                            }
                            qx9 a2 = s8i.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return qx9Var;
                    }
                    une.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                qf6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            qf6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        qf6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(xx9 xx9Var) {
        n66 n66Var = xx9Var.m().b;
        if (n66Var != n66.b && n66Var != n66.c) {
            qf6.j("Failed requirement.");
        } else if (xx9Var.g().d() == null) {
            sx9 sx9Var = new sx9(xx9Var.g(), (sqf) xx9Var);
            xx9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", sx9Var);
            xx9Var.m().a(new oa9(sx9Var, (byte) 2));
        }
    }

    public static final tx9 c(sqf sqfVar) {
        m23 m23Var;
        jri jriVar = new jri((byte) 26);
        rqf f = sqfVar.f();
        if (sqfVar instanceof di5) {
            m23Var = ((di5) sqfVar).d();
        } else {
            m23Var = k23.b;
        }
        f.getClass();
        m23Var.getClass();
        return (tx9) new qqf(f, jriVar, m23Var).b(fd9.a(tx9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
