package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class lv5 extends vu5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient li9 b;
    public transient nv5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof lv5) {
                lv5 lv5Var = (lv5) obj;
                ri9 ri9Var = (ri9) this;
                if (ri9Var.size() == lv5Var.size() && o().size() == lv5Var.o().size()) {
                    for (ez7 ez7Var : lv5Var.o()) {
                        if (ri9Var.e.b(ez7Var.a) != ez7Var.a()) {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final bv5 h() {
        li9 li9Var = this.b;
        if (li9Var == null) {
            bv5 h = super.h();
            this.b = (li9) h;
            return h;
        }
        return li9Var;
    }

    @Override
    public final int hashCode() {
        return daf.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        fkc n = o().n();
        while (n.hasNext()) {
            ez7 ez7Var = (ez7) n.next();
            Arrays.fill(objArr, i, ez7Var.a() + i, ez7Var.a);
            i += ez7Var.a();
        }
        return i;
    }

    @Override
    public final fkc iterator() {
        return new iv5(o().n());
    }

    public final nv5 o() {
        nv5 nv5Var = this.c;
        if (nv5Var == null) {
            if (isEmpty()) {
                nv5Var = si9.s;
            } else {
                nv5Var = new kv5(this, (byte) 0);
            }
            this.c = nv5Var;
        }
        return nv5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
