package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class ru5 extends fv5 {
    public static ru5 g(HashMap hashMap) {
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
    public final vu5 f() {
        ki9 ki9Var = ((ki9) this).n;
        nv5 nv5Var = ki9Var.b;
        if (nv5Var == null) {
            oi9 d = ki9Var.d();
            ki9Var.b = d;
            return d;
        }
        return nv5Var;
    }

    @Override
    public final Collection values() {
        ki9 ki9Var = ((ki9) this).n;
        nv5 nv5Var = ki9Var.b;
        if (nv5Var == null) {
            oi9 d = ki9Var.d();
            ki9Var.b = d;
            return d;
        }
        return nv5Var;
    }
}
