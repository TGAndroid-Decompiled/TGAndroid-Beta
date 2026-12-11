package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class rt5 extends fu5 {
    public static rt5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? jqVar = new jq(i);
        jqVar.G(entrySet);
        return jqVar.E();
    }

    @Override
    public final vt5 f() {
        ch9 ch9Var = ((ch9) this).n;
        nu5 nu5Var = ch9Var.b;
        if (nu5Var == null) {
            gh9 d = ch9Var.d();
            ch9Var.b = d;
            return d;
        }
        return nu5Var;
    }

    @Override
    public final Collection values() {
        ch9 ch9Var = ((ch9) this).n;
        nu5 nu5Var = ch9Var.b;
        if (nu5Var == null) {
            gh9 d = ch9Var.d();
            ch9Var.b = d;
            return d;
        }
        return nu5Var;
    }
}
