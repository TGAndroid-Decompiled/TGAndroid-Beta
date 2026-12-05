package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class hs5 extends vs5 {
    public static hs5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? xpVar = new xp(i);
        xpVar.G(entrySet);
        return xpVar.D();
    }

    @Override
    public final ls5 f() {
        xf9 xf9Var = ((xf9) this).n;
        dt5 dt5Var = xf9Var.b;
        if (dt5Var == null) {
            bg9 d = xf9Var.d();
            xf9Var.b = d;
            return d;
        }
        return dt5Var;
    }

    @Override
    public final Collection values() {
        xf9 xf9Var = ((xf9) this).n;
        dt5 dt5Var = xf9Var.b;
        if (dt5Var == null) {
            bg9 d = xf9Var.d();
            xf9Var.b = d;
            return d;
        }
        return dt5Var;
    }
}
