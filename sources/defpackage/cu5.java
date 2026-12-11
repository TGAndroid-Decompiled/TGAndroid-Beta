package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class cu5 extends sh0 implements Serializable {
    public final transient ih9 e;
    public final transient int f;

    public cu5(ih9 ih9Var, int i) {
        this.e = ih9Var;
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
        return new hu5(this);
    }

    @Override
    public final Collection g() {
        return (vt5) super.g();
    }

    @Override
    public final Iterator h() {
        return new gu5(this);
    }

    @Override
    public final Collection i(Object obj) {
        bu5 bu5Var = (bu5) this.e.get(obj);
        if (bu5Var == null) {
            zt5 zt5Var = bu5.b;
            return dh9.e;
        }
        return bu5Var;
    }

    @Override
    public final Set j() {
        ih9 ih9Var = this.e;
        nu5 nu5Var = ih9Var.b;
        if (nu5Var == null) {
            gh9 d = ih9Var.d();
            ih9Var.b = d;
            return d;
        }
        return nu5Var;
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
    public fu5 a() {
        return this.e;
    }
}
