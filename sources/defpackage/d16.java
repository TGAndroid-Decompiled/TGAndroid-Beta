package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class d16 extends o06 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient tq9 b;
    public transient f16 c;

    @Override
    public final t06 c() {
        tq9 tq9Var = this.b;
        if (tq9Var == null) {
            t06 c = super.c();
            this.b = (tq9) c;
            return c;
        }
        return tq9Var;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d16) {
                d16 d16Var = (d16) obj;
                zq9 zq9Var = (zq9) this;
                if (zq9Var.size() == d16Var.size() && p().size() == d16Var.p().size()) {
                    for (p68 p68Var : d16Var.p()) {
                        if (zq9Var.e.b(p68Var.a) != p68Var.a()) {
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
        jee n = p().n();
        while (n.hasNext()) {
            p68 p68Var = (p68) n.next();
            Arrays.fill(objArr, i, p68Var.a() + i, p68Var.a);
            i += p68Var.a();
        }
        return i;
    }

    @Override
    public final int hashCode() {
        return u6h.c(p());
    }

    @Override
    public final jee iterator() {
        return new a16(p().n());
    }

    public abstract f16 o();

    public final f16 p() {
        f16 f16Var = this.c;
        if (f16Var == null) {
            if (isEmpty()) {
                f16Var = ar9.s;
            } else {
                f16Var = new c16(this, (byte) 0);
            }
            this.c = f16Var;
        }
        return f16Var;
    }

    @Override
    public final String toString() {
        return p().toString();
    }
}
