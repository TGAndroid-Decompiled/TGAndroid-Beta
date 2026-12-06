package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class it5 extends ss5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient ig9 b;
    public transient kt5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof it5) {
                it5 it5Var = (it5) obj;
                og9 og9Var = (og9) this;
                if (og9Var.size() == it5Var.size() && o().size() == it5Var.o().size()) {
                    for (jx7 jx7Var : it5Var.o()) {
                        if (og9Var.e.b(jx7Var.a) != jx7Var.a()) {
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
    public final ys5 h() {
        ig9 ig9Var = this.b;
        if (ig9Var == null) {
            ys5 h = super.h();
            this.b = (ig9) h;
            return h;
        }
        return ig9Var;
    }

    @Override
    public final int hashCode() {
        return j7f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        rhc n = o().n();
        while (n.hasNext()) {
            jx7 jx7Var = (jx7) n.next();
            Arrays.fill(objArr, i, jx7Var.a() + i, jx7Var.a);
            i += jx7Var.a();
        }
        return i;
    }

    @Override
    public final rhc iterator() {
        return new ft5(o().n());
    }

    public final kt5 o() {
        kt5 kt5Var = this.c;
        if (kt5Var == null) {
            if (isEmpty()) {
                kt5Var = pg9.s;
            } else {
                kt5Var = new ht5(this, (byte) 0);
            }
            this.c = kt5Var;
        }
        return kt5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
