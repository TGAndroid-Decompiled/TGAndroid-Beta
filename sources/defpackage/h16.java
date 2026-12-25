package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class h16 extends s06 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient zp9 b;
    public transient j16 c;

    @Override
    public final x06 c() {
        zp9 zp9Var = this.b;
        if (zp9Var == null) {
            x06 c = super.c();
            this.b = (zp9) c;
            return c;
        }
        return zp9Var;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof h16) {
                h16 h16Var = (h16) obj;
                fq9 fq9Var = (fq9) this;
                if (fq9Var.size() == h16Var.size() && p().size() == h16Var.p().size()) {
                    for (g68 g68Var : h16Var.p()) {
                        if (fq9Var.e.b(g68Var.a) != g68Var.a()) {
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
        wtc n = p().n();
        while (n.hasNext()) {
            g68 g68Var = (g68) n.next();
            Arrays.fill(objArr, i, g68Var.a() + i, g68Var.a);
            i += g68Var.a();
        }
        return i;
    }

    @Override
    public final int hashCode() {
        return amf.c(p());
    }

    @Override
    public final wtc iterator() {
        return new e16(p().n());
    }

    public abstract j16 o();

    public final j16 p() {
        j16 j16Var = this.c;
        if (j16Var == null) {
            if (isEmpty()) {
                j16Var = gq9.s;
            } else {
                j16Var = new g16(this, (byte) 0);
            }
            this.c = j16Var;
        }
        return j16Var;
    }

    @Override
    public final String toString() {
        return p().toString();
    }
}
