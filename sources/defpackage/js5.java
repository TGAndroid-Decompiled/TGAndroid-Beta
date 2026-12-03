package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class js5 extends gh0 implements Serializable {
    public final transient xe9 e;
    public final transient int f;

    public js5(xe9 xe9Var, int i) {
        this.e = xe9Var;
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
        return new os5(this);
    }

    @Override
    public final Collection g() {
        return (cs5) super.g();
    }

    @Override
    public final Iterator h() {
        return new ns5(this);
    }

    @Override
    public final Collection i(Object obj) {
        is5 is5Var = (is5) this.e.get(obj);
        if (is5Var == null) {
            gs5 gs5Var = is5.b;
            return se9.e;
        }
        return is5Var;
    }

    @Override
    public final Set j() {
        xe9 xe9Var = this.e;
        us5 us5Var = xe9Var.b;
        if (us5Var == null) {
            ve9 d = xe9Var.d();
            xe9Var.b = d;
            return d;
        }
        return us5Var;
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
    public ms5 a() {
        return this.e;
    }
}
