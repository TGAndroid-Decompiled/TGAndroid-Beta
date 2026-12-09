package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class mu5 extends wt5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient mh9 b;
    public transient ou5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof mu5) {
                mu5 mu5Var = (mu5) obj;
                sh9 sh9Var = (sh9) this;
                if (sh9Var.size() == mu5Var.size() && o().size() == mu5Var.o().size()) {
                    for (oy7 oy7Var : mu5Var.o()) {
                        if (sh9Var.e.b(oy7Var.a) != oy7Var.a()) {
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
    public final cu5 h() {
        mh9 mh9Var = this.b;
        if (mh9Var == null) {
            cu5 h = super.h();
            this.b = (mh9) h;
            return h;
        }
        return mh9Var;
    }

    @Override
    public final int hashCode() {
        return e8f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        lic n = o().n();
        while (n.hasNext()) {
            oy7 oy7Var = (oy7) n.next();
            Arrays.fill(objArr, i, oy7Var.a() + i, oy7Var.a);
            i += oy7Var.a();
        }
        return i;
    }

    @Override
    public final lic iterator() {
        return new ju5(o().n());
    }

    public final ou5 o() {
        ou5 ou5Var = this.c;
        if (ou5Var == null) {
            if (isEmpty()) {
                ou5Var = th9.s;
            } else {
                ou5Var = new lu5(this, (byte) 0);
            }
            this.c = ou5Var;
        }
        return ou5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
