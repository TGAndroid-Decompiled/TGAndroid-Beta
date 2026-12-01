package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class qr5 extends tg0 implements Serializable {
    public final transient he9 e;
    public final transient int f;

    public qr5(he9 he9Var, int i) {
        this.e = he9Var;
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
        return new vr5(this);
    }

    @Override
    public final Collection g() {
        return (jr5) super.g();
    }

    @Override
    public final Iterator h() {
        return new ur5(this);
    }

    @Override
    public final Collection i(Object obj) {
        pr5 pr5Var = (pr5) this.e.get(obj);
        if (pr5Var == null) {
            nr5 nr5Var = pr5.b;
            return ce9.e;
        }
        return pr5Var;
    }

    @Override
    public final Set j() {
        he9 he9Var = this.e;
        bs5 bs5Var = he9Var.b;
        if (bs5Var == null) {
            fe9 d = he9Var.d();
            he9Var.b = d;
            return d;
        }
        return bs5Var;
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
    public tr5 a() {
        return this.e;
    }
}
