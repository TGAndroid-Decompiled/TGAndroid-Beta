package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class st5 extends gu5 {
    public static st5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? jqVar = new jq(i);
        jqVar.G(entrySet);
        return jqVar.D();
    }

    @Override
    public final wt5 f() {
        lh9 lh9Var = ((lh9) this).n;
        ou5 ou5Var = lh9Var.b;
        if (ou5Var == null) {
            ph9 d = lh9Var.d();
            lh9Var.b = d;
            return d;
        }
        return ou5Var;
    }

    @Override
    public final Collection values() {
        lh9 lh9Var = ((lh9) this).n;
        ou5 ou5Var = lh9Var.b;
        if (ou5Var == null) {
            ph9 d = lh9Var.d();
            lh9Var.b = d;
            return d;
        }
        return ou5Var;
    }
}
