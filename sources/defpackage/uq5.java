package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class uq5 extends eq5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient bc9 b;
    public transient wq5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof uq5) {
                uq5 uq5Var = (uq5) obj;
                hc9 hc9Var = (hc9) this;
                if (hc9Var.size() == uq5Var.size() && o().size() == uq5Var.o().size()) {
                    for (at7 at7Var : uq5Var.o()) {
                        if (hc9Var.e.b(at7Var.a) != at7Var.a()) {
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
    public final kq5 h() {
        bc9 bc9Var = this.b;
        if (bc9Var == null) {
            kq5 h = super.h();
            this.b = (bc9) h;
            return h;
        }
        return bc9Var;
    }

    @Override
    public final int hashCode() {
        return a2f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        xcc n = o().n();
        while (n.hasNext()) {
            at7 at7Var = (at7) n.next();
            Arrays.fill(objArr, i, at7Var.a() + i, at7Var.a);
            i += at7Var.a();
        }
        return i;
    }

    @Override
    public final xcc iterator() {
        return new rq5(o().n());
    }

    public final wq5 o() {
        wq5 wq5Var = this.c;
        if (wq5Var == null) {
            if (isEmpty()) {
                wq5Var = ic9.s;
            } else {
                wq5Var = new tq5(this, (byte) 0);
            }
            this.c = wq5Var;
        }
        return wq5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
