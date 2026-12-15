package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class pu5 extends dv5 {
    public static pu5 g(HashMap hashMap) {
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
    public final tu5 f() {
        ii9 ii9Var = ((ii9) this).n;
        lv5 lv5Var = ii9Var.b;
        if (lv5Var == null) {
            mi9 d = ii9Var.d();
            ii9Var.b = d;
            return d;
        }
        return lv5Var;
    }

    @Override
    public final Collection values() {
        ii9 ii9Var = ((ii9) this).n;
        lv5 lv5Var = ii9Var.b;
        if (lv5Var == null) {
            mi9 d = ii9Var.d();
            ii9Var.b = d;
            return d;
        }
        return lv5Var;
    }
}
