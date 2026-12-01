package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class er5 extends sr5 {
    public static er5 g(HashMap hashMap) {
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
    public final ir5 f() {
        yd9 yd9Var = ((yd9) this).n;
        as5 as5Var = yd9Var.b;
        if (as5Var == null) {
            ce9 d = yd9Var.d();
            yd9Var.b = d;
            return d;
        }
        return as5Var;
    }

    @Override
    public final Collection values() {
        yd9 yd9Var = ((yd9) this).n;
        as5 as5Var = yd9Var.b;
        if (as5Var == null) {
            ce9 d = yd9Var.d();
            yd9Var.b = d;
            return d;
        }
        return as5Var;
    }
}
