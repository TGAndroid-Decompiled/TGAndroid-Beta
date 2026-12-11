package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class lu5 extends vt5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient dh9 b;
    public transient nu5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof lu5) {
                lu5 lu5Var = (lu5) obj;
                jh9 jh9Var = (jh9) this;
                if (jh9Var.size() == lu5Var.size() && o().size() == lu5Var.o().size()) {
                    for (by7 by7Var : lu5Var.o()) {
                        if (jh9Var.e.b(by7Var.a) != by7Var.a()) {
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
    public final bu5 h() {
        dh9 dh9Var = this.b;
        if (dh9Var == null) {
            bu5 h = super.h();
            this.b = (dh9) h;
            return h;
        }
        return dh9Var;
    }

    @Override
    public final int hashCode() {
        return v7f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        bic n = o().n();
        while (n.hasNext()) {
            by7 by7Var = (by7) n.next();
            Arrays.fill(objArr, i, by7Var.a() + i, by7Var.a);
            i += by7Var.a();
        }
        return i;
    }

    @Override
    public final bic iterator() {
        return new iu5(o().n());
    }

    public final nu5 o() {
        nu5 nu5Var = this.c;
        if (nu5Var == null) {
            if (isEmpty()) {
                nu5Var = kh9.s;
            } else {
                nu5Var = new ku5(this, (byte) 0);
            }
            this.c = nu5Var;
        }
        return nu5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
