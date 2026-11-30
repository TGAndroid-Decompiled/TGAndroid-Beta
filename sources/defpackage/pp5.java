package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class pp5 extends ig0 implements Serializable {
    public final transient wb9 e;
    public final transient int f;

    public pp5(wb9 wb9Var, int i) {
        this.e = wb9Var;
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
        return new up5(this);
    }

    @Override
    public final Collection g() {
        return (ip5) super.g();
    }

    @Override
    public final Iterator h() {
        return new tp5(this);
    }

    @Override
    public final Collection i(Object obj) {
        op5 op5Var = (op5) this.e.get(obj);
        if (op5Var == null) {
            mp5 mp5Var = op5.b;
            return rb9.e;
        }
        return op5Var;
    }

    @Override
    public final Set j() {
        wb9 wb9Var = this.e;
        aq5 aq5Var = wb9Var.b;
        if (aq5Var == null) {
            ub9 d = wb9Var.d();
            wb9Var.b = d;
            return d;
        }
        return aq5Var;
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
    public sp5 a() {
        return this.e;
    }
}
