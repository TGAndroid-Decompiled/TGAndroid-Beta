package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class ls5 extends hh0 implements Serializable {
    public final transient ye9 e;
    public final transient int f;

    public ls5(ye9 ye9Var, int i) {
        this.e = ye9Var;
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
        return new qs5(this);
    }

    @Override
    public final Collection g() {
        return (es5) super.g();
    }

    @Override
    public final Iterator h() {
        return new ps5(this);
    }

    @Override
    public final Collection i(Object obj) {
        ks5 ks5Var = (ks5) this.e.get(obj);
        if (ks5Var == null) {
            is5 is5Var = ks5.b;
            return te9.e;
        }
        return ks5Var;
    }

    @Override
    public final Set j() {
        ye9 ye9Var = this.e;
        ws5 ws5Var = ye9Var.b;
        if (ws5Var == null) {
            we9 d = ye9Var.d();
            ye9Var.b = d;
            return d;
        }
        return ws5Var;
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
    public os5 a() {
        return this.e;
    }
}
