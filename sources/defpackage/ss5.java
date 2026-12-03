package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class ss5 extends cs5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient se9 b;
    public transient us5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ss5) {
                ss5 ss5Var = (ss5) obj;
                ye9 ye9Var = (ye9) this;
                if (ye9Var.size() == ss5Var.size() && o().size() == ss5Var.o().size()) {
                    for (sv7 sv7Var : ss5Var.o()) {
                        if (ye9Var.e.b(sv7Var.a) != sv7Var.a()) {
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
    public final is5 h() {
        se9 se9Var = this.b;
        if (se9Var == null) {
            is5 h = super.h();
            this.b = (se9) h;
            return h;
        }
        return se9Var;
    }

    @Override
    public final int hashCode() {
        return l5f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        ufc n = o().n();
        while (n.hasNext()) {
            sv7 sv7Var = (sv7) n.next();
            Arrays.fill(objArr, i, sv7Var.a() + i, sv7Var.a);
            i += sv7Var.a();
        }
        return i;
    }

    @Override
    public final ufc iterator() {
        return new ps5(o().n());
    }

    public final us5 o() {
        us5 us5Var = this.c;
        if (us5Var == null) {
            if (isEmpty()) {
                us5Var = ze9.s;
            } else {
                us5Var = new rs5(this, (byte) 0);
            }
            this.c = us5Var;
        }
        return us5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
