package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class ts5 extends ds5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient te9 b;
    public transient vs5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ts5) {
                ts5 ts5Var = (ts5) obj;
                ze9 ze9Var = (ze9) this;
                if (ze9Var.size() == ts5Var.size() && o().size() == ts5Var.o().size()) {
                    for (tv7 tv7Var : ts5Var.o()) {
                        if (ze9Var.e.b(tv7Var.a) != tv7Var.a()) {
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
    public final js5 h() {
        te9 te9Var = this.b;
        if (te9Var == null) {
            js5 h = super.h();
            this.b = (te9) h;
            return h;
        }
        return te9Var;
    }

    @Override
    public final int hashCode() {
        return m5f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        vfc n = o().n();
        while (n.hasNext()) {
            tv7 tv7Var = (tv7) n.next();
            Arrays.fill(objArr, i, tv7Var.a() + i, tv7Var.a);
            i += tv7Var.a();
        }
        return i;
    }

    @Override
    public final vfc iterator() {
        return new qs5(o().n());
    }

    public final vs5 o() {
        vs5 vs5Var = this.c;
        if (vs5Var == null) {
            if (isEmpty()) {
                vs5Var = af9.s;
            } else {
                vs5Var = new ss5(this, (byte) 0);
            }
            this.c = vs5Var;
        }
        return vs5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
