package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class as5 extends os5 {
    public static as5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? xpVar = new xp(i);
        xpVar.G(entrySet);
        return xpVar.E();
    }

    @Override
    public final es5 f() {
        se9 se9Var = ((se9) this).n;
        ws5 ws5Var = se9Var.b;
        if (ws5Var == null) {
            we9 d = se9Var.d();
            se9Var.b = d;
            return d;
        }
        return ws5Var;
    }

    @Override
    public final Collection values() {
        se9 se9Var = ((se9) this).n;
        ws5 ws5Var = se9Var.b;
        if (ws5Var == null) {
            we9 d = se9Var.d();
            se9Var.b = d;
            return d;
        }
        return ws5Var;
    }
}
