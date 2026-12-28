package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class nv5 extends yu5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient oh9 b;
    public transient pv5 c;

    @Override
    public final dv5 c() {
        oh9 oh9Var = this.b;
        if (oh9Var == null) {
            dv5 c = super.c();
            this.b = (oh9) c;
            return c;
        }
        return oh9Var;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof nv5) {
                nv5 nv5Var = (nv5) obj;
                uh9 uh9Var = (uh9) this;
                if (uh9Var.size() == nv5Var.size() && p().size() == nv5Var.p().size()) {
                    for (iz7 iz7Var : nv5Var.p()) {
                        if (uh9Var.e.b(iz7Var.a) != iz7Var.a()) {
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
    public final int g(int i, Object[] objArr) {
        b5f n = p().n();
        while (n.hasNext()) {
            iz7 iz7Var = (iz7) n.next();
            Arrays.fill(objArr, i, iz7Var.a() + i, iz7Var.a);
            i += iz7Var.a();
        }
        return i;
    }

    @Override
    public final int hashCode() {
        return jxh.c(p());
    }

    @Override
    public final b5f iterator() {
        return new kv5(p().n());
    }

    public abstract pv5 o();

    public final pv5 p() {
        pv5 pv5Var = this.c;
        if (pv5Var == null) {
            if (isEmpty()) {
                pv5Var = vh9.s;
            } else {
                pv5Var = new mv5(this, (byte) 0);
            }
            this.c = pv5Var;
        }
        return pv5Var;
    }

    @Override
    public final String toString() {
        return p().toString();
    }
}
