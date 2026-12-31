package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class fs5 extends rr5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient wd9 b;
    public transient hs5 c;

    @Override
    public final vr5 c() {
        wd9 wd9Var = this.b;
        if (wd9Var == null) {
            vr5 c = super.c();
            this.b = (wd9) c;
            return c;
        }
        return wd9Var;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof fs5) {
                fs5 fs5Var = (fs5) obj;
                ce9 ce9Var = (ce9) this;
                if (ce9Var.size() == fs5Var.size() && p().size() == fs5Var.p().size()) {
                    for (hw7 hw7Var : fs5Var.p()) {
                        if (ce9Var.e.b(hw7Var.a) != hw7Var.a()) {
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
        vgf n = p().n();
        while (n.hasNext()) {
            hw7 hw7Var = (hw7) n.next();
            Arrays.fill(objArr, i, hw7Var.a() + i, hw7Var.a);
            i += hw7Var.a();
        }
        return i;
    }

    @Override
    public final int hashCode() {
        return d9i.c(p());
    }

    @Override
    public final vgf iterator() {
        return new cs5(p().n());
    }

    public abstract hs5 o();

    public final hs5 p() {
        hs5 hs5Var = this.c;
        if (hs5Var == null) {
            if (isEmpty()) {
                hs5Var = de9.s;
            } else {
                hs5Var = new es5(this, (byte) 0);
            }
            this.c = hs5Var;
        }
        return hs5Var;
    }

    @Override
    public final String toString() {
        return p().toString();
    }
}
