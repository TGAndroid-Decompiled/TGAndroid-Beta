package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class ep5 extends sp5 {
    public static ep5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? kpVar = new kp(i);
        kpVar.G(entrySet);
        return kpVar.D();
    }

    @Override
    public final ip5 f() {
        qb9 qb9Var = ((qb9) this).n;
        aq5 aq5Var = qb9Var.b;
        if (aq5Var == null) {
            ub9 d = qb9Var.d();
            qb9Var.b = d;
            return d;
        }
        return aq5Var;
    }

    @Override
    public final Collection values() {
        qb9 qb9Var = ((qb9) this).n;
        aq5 aq5Var = qb9Var.b;
        if (aq5Var == null) {
            ub9 d = qb9Var.d();
            qb9Var.b = d;
            return d;
        }
        return aq5Var;
    }
}
