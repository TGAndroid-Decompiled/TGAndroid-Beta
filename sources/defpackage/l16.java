package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class l16 extends w06 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient zq9 b;
    public transient n16 c;

    @Override
    public final b16 c() {
        zq9 zq9Var = this.b;
        if (zq9Var == null) {
            b16 c = super.c();
            this.b = (zq9) c;
            return c;
        }
        return zq9Var;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof l16) {
                l16 l16Var = (l16) obj;
                fr9 fr9Var = (fr9) this;
                if (fr9Var.size() == l16Var.size() && p().size() == l16Var.p().size()) {
                    for (u68 u68Var : l16Var.p()) {
                        if (fr9Var.e.b(u68Var.a) != u68Var.a()) {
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
        fvc n = p().n();
        while (n.hasNext()) {
            u68 u68Var = (u68) n.next();
            Arrays.fill(objArr, i, u68Var.a() + i, u68Var.a);
            i += u68Var.a();
        }
        return i;
    }

    @Override
    public final int hashCode() {
        return inf.c(p());
    }

    @Override
    public final fvc iterator() {
        return new i16(p().n());
    }

    public abstract n16 o();

    public final n16 p() {
        n16 n16Var = this.c;
        if (n16Var == null) {
            if (isEmpty()) {
                n16Var = gr9.s;
            } else {
                n16Var = new k16(this, (byte) 0);
            }
            this.c = n16Var;
        }
        return n16Var;
    }

    @Override
    public final String toString() {
        return p().toString();
    }
}
