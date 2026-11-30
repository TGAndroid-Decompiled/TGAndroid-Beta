package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class cr5 extends mq5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient yc9 b;
    public transient er5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof cr5) {
                cr5 cr5Var = (cr5) obj;
                ed9 ed9Var = (ed9) this;
                if (ed9Var.size() == cr5Var.size() && o().size() == cr5Var.o().size()) {
                    for (yt7 yt7Var : cr5Var.o()) {
                        if (ed9Var.e.b(yt7Var.a) != yt7Var.a()) {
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
    public final sq5 h() {
        yc9 yc9Var = this.b;
        if (yc9Var == null) {
            sq5 h = super.h();
            this.b = (yc9) h;
            return h;
        }
        return yc9Var;
    }

    @Override
    public final int hashCode() {
        return i3f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        tdc n = o().n();
        while (n.hasNext()) {
            yt7 yt7Var = (yt7) n.next();
            Arrays.fill(objArr, i, yt7Var.a() + i, yt7Var.a);
            i += yt7Var.a();
        }
        return i;
    }

    @Override
    public final tdc iterator() {
        return new zq5(o().n());
    }

    public final er5 o() {
        er5 er5Var = this.c;
        if (er5Var == null) {
            if (isEmpty()) {
                er5Var = fd9.s;
            } else {
                er5Var = new br5(this, (byte) 0);
            }
            this.c = er5Var;
        }
        return er5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
