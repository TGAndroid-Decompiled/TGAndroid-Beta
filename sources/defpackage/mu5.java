package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class mu5 extends av5 {
    public static mu5 g(HashMap hashMap) {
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
    public final qu5 f() {
        ei9 ei9Var = ((ei9) this).n;
        iv5 iv5Var = ei9Var.b;
        if (iv5Var == null) {
            ii9 d = ei9Var.d();
            ei9Var.b = d;
            return d;
        }
        return iv5Var;
    }

    @Override
    public final Collection values() {
        ei9 ei9Var = ((ei9) this).n;
        iv5 iv5Var = ei9Var.b;
        if (iv5Var == null) {
            ii9 d = ei9Var.d();
            ei9Var.b = d;
            return d;
        }
        return iv5Var;
    }
}
