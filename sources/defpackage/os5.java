package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class os5 extends ct5 {
    public static os5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? cqVar = new cq(i);
        cqVar.G(entrySet);
        return cqVar.E();
    }

    @Override
    public final ss5 f() {
        hg9 hg9Var = ((hg9) this).n;
        kt5 kt5Var = hg9Var.b;
        if (kt5Var == null) {
            lg9 d = hg9Var.d();
            hg9Var.b = d;
            return d;
        }
        return kt5Var;
    }

    @Override
    public final Collection values() {
        hg9 hg9Var = ((hg9) this).n;
        kt5 kt5Var = hg9Var.b;
        if (kt5Var == null) {
            lg9 d = hg9Var.d();
            hg9Var.b = d;
            return d;
        }
        return kt5Var;
    }
}
