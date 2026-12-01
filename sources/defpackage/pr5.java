package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class pr5 extends tg0 implements Serializable {
    public final transient ee9 e;
    public final transient int f;

    public pr5(ee9 ee9Var, int i) {
        this.e = ee9Var;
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
        return new ur5(this);
    }

    @Override
    public final Collection g() {
        return (ir5) super.g();
    }

    @Override
    public final Iterator h() {
        return new tr5(this);
    }

    @Override
    public final Collection i(Object obj) {
        or5 or5Var = (or5) this.e.get(obj);
        if (or5Var == null) {
            mr5 mr5Var = or5.b;
            return zd9.e;
        }
        return or5Var;
    }

    @Override
    public final Set j() {
        ee9 ee9Var = this.e;
        as5 as5Var = ee9Var.b;
        if (as5Var == null) {
            ce9 d = ee9Var.d();
            ee9Var.b = d;
            return d;
        }
        return as5Var;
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
    public sr5 a() {
        return this.e;
    }
}
