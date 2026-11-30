package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class tq5 extends ig0 implements Serializable {
    public final transient dd9 e;
    public final transient int f;

    public tq5(dd9 dd9Var, int i) {
        this.e = dd9Var;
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
        return new yq5(this);
    }

    @Override
    public final Collection g() {
        return (mq5) super.g();
    }

    @Override
    public final Iterator h() {
        return new xq5(this);
    }

    @Override
    public final Collection i(Object obj) {
        sq5 sq5Var = (sq5) this.e.get(obj);
        if (sq5Var == null) {
            qq5 qq5Var = sq5.b;
            return yc9.e;
        }
        return sq5Var;
    }

    @Override
    public final Set j() {
        dd9 dd9Var = this.e;
        er5 er5Var = dd9Var.b;
        if (er5Var == null) {
            bd9 d = dd9Var.d();
            dd9Var.b = d;
            return d;
        }
        return er5Var;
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
    public wq5 a() {
        return this.e;
    }
}
