package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class cv5 extends sh0 implements Serializable {
    public final transient qi9 e;
    public final transient int f;

    public cv5(qi9 qi9Var, int i) {
        this.e = qi9Var;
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
        return new hv5(this);
    }

    @Override
    public final Collection g() {
        return (vu5) super.g();
    }

    @Override
    public final Iterator h() {
        return new gv5(this);
    }

    @Override
    public final Collection i(Object obj) {
        bv5 bv5Var = (bv5) this.e.get(obj);
        if (bv5Var == null) {
            zu5 zu5Var = bv5.b;
            return li9.e;
        }
        return bv5Var;
    }

    @Override
    public final Set j() {
        qi9 qi9Var = this.e;
        nv5 nv5Var = qi9Var.b;
        if (nv5Var == null) {
            oi9 d = qi9Var.d();
            qi9Var.b = d;
            return d;
        }
        return nv5Var;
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
    public fv5 a() {
        return this.e;
    }
}
