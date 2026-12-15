package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class jv5 extends tu5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient ji9 b;
    public transient lv5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof jv5) {
                jv5 jv5Var = (jv5) obj;
                pi9 pi9Var = (pi9) this;
                if (pi9Var.size() == jv5Var.size() && o().size() == jv5Var.o().size()) {
                    for (cz7 cz7Var : jv5Var.o()) {
                        if (pi9Var.e.b(cz7Var.a) != cz7Var.a()) {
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
    public final zu5 h() {
        ji9 ji9Var = this.b;
        if (ji9Var == null) {
            zu5 h = super.h();
            this.b = (ji9) h;
            return h;
        }
        return ji9Var;
    }

    @Override
    public final int hashCode() {
        return baf.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        dkc n = o().n();
        while (n.hasNext()) {
            cz7 cz7Var = (cz7) n.next();
            Arrays.fill(objArr, i, cz7Var.a() + i, cz7Var.a);
            i += cz7Var.a();
        }
        return i;
    }

    @Override
    public final dkc iterator() {
        return new gv5(o().n());
    }

    public final lv5 o() {
        lv5 lv5Var = this.c;
        if (lv5Var == null) {
            if (isEmpty()) {
                lv5Var = qi9.s;
            } else {
                lv5Var = new iv5(this, (byte) 0);
            }
            this.c = lv5Var;
        }
        return lv5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
