package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class ev5 extends ii0 implements Serializable {
    public final transient th9 e;
    public final transient int f;

    public ev5(th9 th9Var, int i) {
        this.e = th9Var;
        this.f = i;
    }

    @Override
    public final boolean c(Object obj) {
        if (obj != null && super.c(obj)) {
            return true;
        }
        return false;
    }

    @Override
    public final Collection e() {
        return new jv5(this);
    }

    @Override
    public final Collection g() {
        return (yu5) super.g();
    }

    @Override
    public final Iterator h() {
        return new iv5(this);
    }

    @Override
    public final Collection i(Object obj) {
        dv5 dv5Var = (dv5) this.e.get(obj);
        if (dv5Var == null) {
            xr4 xr4Var = dv5.b;
            return oh9.e;
        }
        return dv5Var;
    }

    @Override
    public final Set j() {
        return this.e.keySet();
    }

    @Override
    public final boolean k(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int l() {
        return this.f;
    }

    @Override
    public hv5 a() {
        return this.e;
    }
}
