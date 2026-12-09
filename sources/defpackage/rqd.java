package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class rqd {
    public static final um7 a = new um7((byte) 25);
    public static final yje b = new Object();
    public static final dl5 c = new dl5((byte) 25);

    public static final l1a a(m43 m43Var) {
        n1a n1aVar;
        Bundle bundle;
        m43Var.getClass();
        s1a s1aVar = (s1a) m43Var.b(a);
        if (s1aVar != null) {
            kqc kqcVar = (kqc) m43Var.b(b);
            if (kqcVar != null) {
                Bundle bundle2 = (Bundle) m43Var.b(c);
                String str = (String) m43Var.b(edf.e);
                if (str != null) {
                    r1a d = s1aVar.g().d();
                    if (d instanceof n1a) {
                        n1aVar = (n1a) d;
                    } else {
                        n1aVar = null;
                    }
                    if (n1aVar != null) {
                        LinkedHashMap linkedHashMap = c(kqcVar).b;
                        l1a l1aVar = (l1a) linkedHashMap.get(str);
                        if (l1aVar == null) {
                            Class[] clsArr = l1a.f;
                            n1aVar.a();
                            Bundle bundle3 = n1aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = n1aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = n1aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                n1aVar.c = null;
                            }
                            l1a a2 = v7f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return l1aVar;
                    }
                    bqb.d("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                jh6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            jh6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        jh6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(s1a s1aVar) {
        s86 s86Var = s1aVar.m().b;
        if (s86Var != s86.b && s86Var != s86.c) {
            jh6.j("Failed requirement.");
        } else if (s1aVar.g().d() == null) {
            n1a n1aVar = new n1a(s1aVar.g(), (kqc) s1aVar);
            s1aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", n1aVar);
            s1aVar.m().a(new de9(n1aVar, (byte) 2));
        }
    }

    public static final o1a c(kqc kqcVar) {
        m43 m43Var;
        edf edfVar = new edf((byte) 25);
        jqc f = kqcVar.f();
        if (kqcVar instanceof ck5) {
            m43Var = ((ck5) kqcVar).d();
        } else {
            m43Var = k43.b;
        }
        f.getClass();
        m43Var.getClass();
        return (o1a) new kv9(f, edfVar, m43Var).t(vg9.a(o1a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
