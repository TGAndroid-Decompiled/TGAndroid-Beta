package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class mv5 extends sh0 implements Serializable {
    public final transient lk9 e;
    public final transient int f;

    public mv5(lk9 lk9Var, int i) {
        this.e = lk9Var;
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
        return new rv5(this);
    }

    @Override
    public final Collection g() {
        return (fv5) super.g();
    }

    @Override
    public final Iterator h() {
        return new qv5(this);
    }

    @Override
    public final Collection i(Object obj) {
        lv5 lv5Var = (lv5) this.e.get(obj);
        if (lv5Var == null) {
            jv5 jv5Var = lv5.b;
            return gk9.e;
        }
        return lv5Var;
    }

    @Override
    public final Set j() {
        lk9 lk9Var = this.e;
        xv5 xv5Var = lk9Var.b;
        if (xv5Var == null) {
            jk9 d = lk9Var.d();
            lk9Var.b = d;
            return d;
        }
        return xv5Var;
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
    public pv5 a() {
        return this.e;
    }
}
