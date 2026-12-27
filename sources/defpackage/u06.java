package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class u06 extends bj0 implements Serializable {
    public final transient yq9 e;
    public final transient int f;

    public u06(yq9 yq9Var, int i) {
        this.e = yq9Var;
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
        return new z06(this);
    }

    @Override
    public final Collection g() {
        return (o06) super.g();
    }

    @Override
    public final Iterator h() {
        return new y06(this);
    }

    @Override
    public final Collection i(Object obj) {
        t06 t06Var = (t06) this.e.get(obj);
        if (t06Var == null) {
            vv4 vv4Var = t06.b;
            return tq9.e;
        }
        return t06Var;
    }

    @Override
    public final Set j() {
        return this.e.keySet();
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
    public x06 a() {
        return this.e;
    }
}
