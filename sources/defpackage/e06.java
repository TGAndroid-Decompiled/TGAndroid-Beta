package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class e06 extends pz5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient hp9 b;
    public transient g06 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof e06) {
                e06 e06Var = (e06) obj;
                np9 np9Var = (np9) this;
                if (np9Var.size() == e06Var.size() && p().size() == e06Var.p().size()) {
                    for (f58 f58Var : e06Var.p()) {
                        if (np9Var.e.b(f58Var.a) != f58Var.a()) {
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
    public final uz5 f() {
        hp9 hp9Var = this.b;
        if (hp9Var == null) {
            uz5 f = super.f();
            this.b = (hp9) f;
            return f;
        }
        return hp9Var;
    }

    @Override
    public final int g(int i, Object[] objArr) {
        xsc n = p().n();
        while (n.hasNext()) {
            f58 f58Var = (f58) n.next();
            Arrays.fill(objArr, i, f58Var.a() + i, f58Var.a);
            i += f58Var.a();
        }
        return i;
    }

    @Override
    public final int hashCode() {
        return vkf.c(p());
    }

    @Override
    public final xsc iterator() {
        return new b06(p().n());
    }

    public abstract g06 o();

    public final g06 p() {
        g06 g06Var = this.c;
        if (g06Var == null) {
            if (isEmpty()) {
                g06Var = op9.s;
            } else {
                g06Var = new d06(this, (byte) 0);
            }
            this.c = g06Var;
        }
        return g06Var;
    }

    @Override
    public final String toString() {
        return p().toString();
    }
}
