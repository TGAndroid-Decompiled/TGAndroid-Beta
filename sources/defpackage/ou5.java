package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class ou5 extends cv5 {
    public static ou5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? kqVar = new kq(i);
        kqVar.E(entrySet);
        return kqVar.C();
    }

    @Override
    public final su5 f() {
        hi9 hi9Var = ((hi9) this).n;
        kv5 kv5Var = hi9Var.b;
        if (kv5Var == null) {
            li9 d = hi9Var.d();
            hi9Var.b = d;
            return d;
        }
        return kv5Var;
    }

    @Override
    public final Collection values() {
        hi9 hi9Var = ((hi9) this).n;
        kv5 kv5Var = hi9Var.b;
        if (kv5Var == null) {
            li9 d = hi9Var.d();
            hi9Var.b = d;
            return d;
        }
        return kv5Var;
    }
}
