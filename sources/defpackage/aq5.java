package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class aq5 extends oq5 {
    public static aq5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? kqVar = new kq(i);
        kqVar.G(entrySet);
        return kqVar.E();
    }

    @Override
    public final eq5 f() {
        ac9 ac9Var = ((ac9) this).n;
        wq5 wq5Var = ac9Var.b;
        if (wq5Var == null) {
            ec9 d = ac9Var.d();
            ac9Var.b = d;
            return d;
        }
        return wq5Var;
    }

    @Override
    public final Collection values() {
        ac9 ac9Var = ((ac9) this).n;
        wq5 wq5Var = ac9Var.b;
        if (wq5Var == null) {
            ec9 d = ac9Var.d();
            ac9Var.b = d;
            return d;
        }
        return wq5Var;
    }
}
