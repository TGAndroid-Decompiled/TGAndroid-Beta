package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class fr5 extends tr5 {
    public static fr5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? jpVar = new jp(i);
        jpVar.F(entrySet);
        return jpVar.D();
    }

    @Override
    public final jr5 f() {
        be9 be9Var = ((be9) this).n;
        bs5 bs5Var = be9Var.b;
        if (bs5Var == null) {
            fe9 d = be9Var.d();
            be9Var.b = d;
            return d;
        }
        return bs5Var;
    }

    @Override
    public final Collection values() {
        be9 be9Var = ((be9) this).n;
        bs5 bs5Var = be9Var.b;
        if (bs5Var == null) {
            fe9 d = be9Var.d();
            be9Var.b = d;
            return d;
        }
        return bs5Var;
    }
}
