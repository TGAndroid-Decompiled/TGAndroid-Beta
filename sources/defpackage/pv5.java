package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class pv5 extends av5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient gj9 b;
    public transient rv5 c;

    @Override
    public final fv5 c() {
        gj9 gj9Var = this.b;
        if (gj9Var == null) {
            fv5 c = super.c();
            this.b = (gj9) c;
            return c;
        }
        return gj9Var;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof pv5) {
                pv5 pv5Var = (pv5) obj;
                mj9 mj9Var = (mj9) this;
                if (mj9Var.size() == pv5Var.size() && p().size() == pv5Var.p().size()) {
                    for (o08 o08Var : pv5Var.p()) {
                        if (mj9Var.e.b(o08Var.a) != o08Var.a()) {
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
        s8f n = p().n();
        while (n.hasNext()) {
            o08 o08Var = (o08) n.next();
            Arrays.fill(objArr, i, o08Var.a() + i, o08Var.a);
            i += o08Var.a();
        }
        return i;
    }

    @Override
    public final int hashCode() {
        return b1i.c(p());
    }

    @Override
    public final s8f iterator() {
        return new mv5(p().n());
    }

    public abstract rv5 o();

    public final rv5 p() {
        rv5 rv5Var = this.c;
        if (rv5Var == null) {
            if (isEmpty()) {
                rv5Var = nj9.s;
            } else {
                rv5Var = new ov5(this, (byte) 0);
            }
            this.c = rv5Var;
        }
        return rv5Var;
    }

    @Override
    public final String toString() {
        return p().toString();
    }
}
