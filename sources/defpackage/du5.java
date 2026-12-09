package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class du5 extends rh0 implements Serializable {
    public final transient rh9 e;
    public final transient int f;

    public du5(rh9 rh9Var, int i) {
        this.e = rh9Var;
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
        return new iu5(this);
    }

    @Override
    public final Collection g() {
        return (wt5) super.g();
    }

    @Override
    public final Iterator h() {
        return new hu5(this);
    }

    @Override
    public final Collection i(Object obj) {
        cu5 cu5Var = (cu5) this.e.get(obj);
        if (cu5Var == null) {
            au5 au5Var = cu5.b;
            return mh9.e;
        }
        return cu5Var;
    }

    @Override
    public final Set j() {
        rh9 rh9Var = this.e;
        ou5 ou5Var = rh9Var.b;
        if (ou5Var == null) {
            ph9 d = rh9Var.d();
            rh9Var.b = d;
            return d;
        }
        return ou5Var;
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
    public gu5 a() {
        return this.e;
    }
}
