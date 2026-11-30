package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class iq5 extends wq5 {
    public static iq5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? kpVar = new kp(i);
        kpVar.G(entrySet);
        return kpVar.E();
    }

    @Override
    public final mq5 f() {
        xc9 xc9Var = ((xc9) this).n;
        er5 er5Var = xc9Var.b;
        if (er5Var == null) {
            bd9 d = xc9Var.d();
            xc9Var.b = d;
            return d;
        }
        return er5Var;
    }

    @Override
    public final Collection values() {
        xc9 xc9Var = ((xc9) this).n;
        er5 er5Var = xc9Var.b;
        if (er5Var == null) {
            bd9 d = xc9Var.d();
            xc9Var.b = d;
            return d;
        }
        return er5Var;
    }
}
