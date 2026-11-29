package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class lq5 extends jh0 implements Serializable {
    public final transient gc9 e;
    public final transient int f;

    public lq5(gc9 gc9Var, int i) {
        this.e = gc9Var;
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
        return new qq5(this);
    }

    @Override
    public final Collection g() {
        return (eq5) super.g();
    }

    @Override
    public final Iterator h() {
        return new pq5(this);
    }

    @Override
    public final Collection i(Object obj) {
        kq5 kq5Var = (kq5) this.e.get(obj);
        if (kq5Var == null) {
            iq5 iq5Var = kq5.b;
            return bc9.e;
        }
        return kq5Var;
    }

    @Override
    public final Set j() {
        gc9 gc9Var = this.e;
        wq5 wq5Var = gc9Var.b;
        if (wq5Var == null) {
            ec9 d = gc9Var.d();
            gc9Var.b = d;
            return d;
        }
        return wq5Var;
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
    public oq5 a() {
        return this.e;
    }
}
