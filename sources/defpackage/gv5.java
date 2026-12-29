package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class gv5 extends ii0 implements Serializable {
    public final transient lj9 e;
    public final transient int f;

    public gv5(lj9 lj9Var, int i) {
        this.e = lj9Var;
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
        return new lv5(this);
    }

    @Override
    public final Collection g() {
        return (av5) super.g();
    }

    @Override
    public final Iterator h() {
        return new kv5(this);
    }

    @Override
    public final Collection i(Object obj) {
        fv5 fv5Var = (fv5) this.e.get(obj);
        if (fv5Var == null) {
            yr4 yr4Var = fv5.b;
            return gj9.e;
        }
        return fv5Var;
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
    public jv5 a() {
        return this.e;
    }
}
