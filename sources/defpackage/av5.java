package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class av5 extends sh0 implements Serializable {
    public final transient oi9 e;
    public final transient int f;

    public av5(oi9 oi9Var, int i) {
        this.e = oi9Var;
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
        return new fv5(this);
    }

    @Override
    public final Collection g() {
        return (tu5) super.g();
    }

    @Override
    public final Iterator h() {
        return new ev5(this);
    }

    @Override
    public final Collection i(Object obj) {
        zu5 zu5Var = (zu5) this.e.get(obj);
        if (zu5Var == null) {
            xu5 xu5Var = zu5.b;
            return ji9.e;
        }
        return zu5Var;
    }

    @Override
    public final Set j() {
        oi9 oi9Var = this.e;
        lv5 lv5Var = oi9Var.b;
        if (lv5Var == null) {
            mi9 d = oi9Var.d();
            oi9Var.b = d;
            return d;
        }
        return lv5Var;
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
    public dv5 a() {
        return this.e;
    }
}
