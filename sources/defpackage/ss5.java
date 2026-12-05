package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class ss5 extends hh0 implements Serializable {
    public final transient dg9 e;
    public final transient int f;

    public ss5(dg9 dg9Var, int i) {
        this.e = dg9Var;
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
        return new xs5(this);
    }

    @Override
    public final Collection g() {
        return (ls5) super.g();
    }

    @Override
    public final Iterator h() {
        return new ws5(this);
    }

    @Override
    public final Collection i(Object obj) {
        rs5 rs5Var = (rs5) this.e.get(obj);
        if (rs5Var == null) {
            ps5 ps5Var = rs5.b;
            return yf9.e;
        }
        return rs5Var;
    }

    @Override
    public final Set j() {
        dg9 dg9Var = this.e;
        dt5 dt5Var = dg9Var.b;
        if (dt5Var == null) {
            bg9 d = dg9Var.d();
            dg9Var.b = d;
            return d;
        }
        return dt5Var;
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
    public vs5 a() {
        return this.e;
    }
}
