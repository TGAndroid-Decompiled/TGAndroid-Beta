package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class us5 extends es5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient te9 b;
    public transient ws5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof us5) {
                us5 us5Var = (us5) obj;
                ze9 ze9Var = (ze9) this;
                if (ze9Var.size() == us5Var.size() && o().size() == us5Var.o().size()) {
                    for (tv7 tv7Var : us5Var.o()) {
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
    public final ks5 h() {
        te9 te9Var = this.b;
        if (te9Var == null) {
            ks5 h = super.h();
            this.b = (te9) h;
            return h;
        }
        return te9Var;
    }

    @Override
    public final int hashCode() {
        return l5f.c(o());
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
        return new rs5(o().n());
    }

    public final ws5 o() {
        ws5 ws5Var = this.c;
        if (ws5Var == null) {
            if (isEmpty()) {
                ws5Var = af9.s;
            } else {
                ws5Var = new ts5(this, (byte) 0);
            }
            this.c = ws5Var;
        }
        return ws5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
