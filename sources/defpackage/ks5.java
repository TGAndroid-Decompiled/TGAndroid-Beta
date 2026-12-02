package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class ks5 extends gh0 implements Serializable {
    public final transient ye9 e;
    public final transient int f;

    public ks5(ye9 ye9Var, int i) {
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
        return new ps5(this);
    }

    @Override
    public final Collection g() {
        return (ds5) super.g();
    }

    @Override
    public final Iterator h() {
        return new os5(this);
    }

    @Override
    public final Collection i(Object obj) {
        js5 js5Var = (js5) this.e.get(obj);
        if (js5Var == null) {
            hs5 hs5Var = js5.b;
            return te9.e;
        }
        return js5Var;
    }

    @Override
    public final Set j() {
        ye9 ye9Var = this.e;
        vs5 vs5Var = ye9Var.b;
        if (vs5Var == null) {
            we9 d = ye9Var.d();
            ye9Var.b = d;
            return d;
        }
        return vs5Var;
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
    public ns5 a() {
        return this.e;
    }
}
