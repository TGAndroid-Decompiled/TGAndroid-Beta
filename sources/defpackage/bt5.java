package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class bt5 extends ls5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient yf9 b;
    public transient dt5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof bt5) {
                bt5 bt5Var = (bt5) obj;
                eg9 eg9Var = (eg9) this;
                if (eg9Var.size() == bt5Var.size() && o().size() == bt5Var.o().size()) {
                    for (cx7 cx7Var : bt5Var.o()) {
                        if (eg9Var.e.b(cx7Var.a) != cx7Var.a()) {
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
    public final rs5 h() {
        yf9 yf9Var = this.b;
        if (yf9Var == null) {
            rs5 h = super.h();
            this.b = (yf9) h;
            return h;
        }
        return yf9Var;
    }

    @Override
    public final int hashCode() {
        return f7f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        khc n = o().n();
        while (n.hasNext()) {
            cx7 cx7Var = (cx7) n.next();
            Arrays.fill(objArr, i, cx7Var.a() + i, cx7Var.a);
            i += cx7Var.a();
        }
        return i;
    }

    @Override
    public final khc iterator() {
        return new ys5(o().n());
    }

    public final dt5 o() {
        dt5 dt5Var = this.c;
        if (dt5Var == null) {
            if (isEmpty()) {
                dt5Var = fg9.s;
            } else {
                dt5Var = new at5(this, (byte) 0);
            }
            this.c = dt5Var;
        }
        return dt5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
