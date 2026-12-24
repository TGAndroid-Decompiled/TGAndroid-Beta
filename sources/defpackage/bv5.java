package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class bv5 extends pv5 {
    public static bv5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? kqVar = new kq(i);
        kqVar.F(entrySet);
        return kqVar.D();
    }

    @Override
    public final fv5 f() {
        fk9 fk9Var = ((fk9) this).n;
        xv5 xv5Var = fk9Var.b;
        if (xv5Var == null) {
            jk9 d = fk9Var.d();
            fk9Var.b = d;
            return d;
        }
        return xv5Var;
    }

    @Override
    public final Collection values() {
        fk9 fk9Var = ((fk9) this).n;
        xv5 xv5Var = fk9Var.b;
        if (xv5Var == null) {
            jk9 d = fk9Var.d();
            fk9Var.b = d;
            return d;
        }
        return xv5Var;
    }
}
