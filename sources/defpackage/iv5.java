package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class iv5 extends su5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient ii9 b;
    public transient kv5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof iv5) {
                iv5 iv5Var = (iv5) obj;
                oi9 oi9Var = (oi9) this;
                if (oi9Var.size() == iv5Var.size() && o().size() == iv5Var.o().size()) {
                    for (bz7 bz7Var : iv5Var.o()) {
                        if (oi9Var.e.b(bz7Var.a) != bz7Var.a()) {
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
    public final yu5 h() {
        ii9 ii9Var = this.b;
        if (ii9Var == null) {
            yu5 h = super.h();
            this.b = (ii9) h;
            return h;
        }
        return ii9Var;
    }

    @Override
    public final int hashCode() {
        return z9f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        bkc n = o().n();
        while (n.hasNext()) {
            bz7 bz7Var = (bz7) n.next();
            Arrays.fill(objArr, i, bz7Var.a() + i, bz7Var.a);
            i += bz7Var.a();
        }
        return i;
    }

    @Override
    public final bkc iterator() {
        return new fv5(o().n());
    }

    public final kv5 o() {
        kv5 kv5Var = this.c;
        if (kv5Var == null) {
            if (isEmpty()) {
                kv5Var = pi9.s;
            } else {
                kv5Var = new hv5(this, (byte) 0);
            }
            this.c = kv5Var;
        }
        return kv5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
