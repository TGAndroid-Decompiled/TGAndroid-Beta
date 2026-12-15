package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class gv5 extends qu5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient fi9 b;
    public transient iv5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof gv5) {
                gv5 gv5Var = (gv5) obj;
                li9 li9Var = (li9) this;
                if (li9Var.size() == gv5Var.size() && o().size() == gv5Var.o().size()) {
                    for (yy7 yy7Var : gv5Var.o()) {
                        if (li9Var.e.b(yy7Var.a) != yy7Var.a()) {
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
    public final wu5 h() {
        fi9 fi9Var = this.b;
        if (fi9Var == null) {
            wu5 h = super.h();
            this.b = (fi9) h;
            return h;
        }
        return fi9Var;
    }

    @Override
    public final int hashCode() {
        return p9f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        ujc n = o().n();
        while (n.hasNext()) {
            yy7 yy7Var = (yy7) n.next();
            Arrays.fill(objArr, i, yy7Var.a() + i, yy7Var.a);
            i += yy7Var.a();
        }
        return i;
    }

    @Override
    public final ujc iterator() {
        return new dv5(o().n());
    }

    public final iv5 o() {
        iv5 iv5Var = this.c;
        if (iv5Var == null) {
            if (isEmpty()) {
                iv5Var = mi9.s;
            } else {
                iv5Var = new fv5(this, (byte) 0);
            }
            this.c = iv5Var;
        }
        return iv5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
