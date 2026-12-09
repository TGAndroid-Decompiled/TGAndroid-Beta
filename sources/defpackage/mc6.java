package defpackage;

import java.util.List;
public final class mc6 implements oga {
    public final oga a;
    public final oga b;

    public mc6(oga ogaVar, oga ogaVar2) {
        ogaVar.getClass();
        ogaVar2.getClass();
        this.a = ogaVar;
        this.b = ogaVar2;
    }

    @Override
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final int d(String str) {
        str.getClass();
        Integer b = ylb.b(str);
        if (b != null) {
            return b.intValue();
        }
        jh6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final b8f e() {
        return hmb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof mc6) {
                mc6 mc6Var = (mc6) obj;
                if (!hx5.a(this.a, mc6Var.a) || !hx5.a(this.b, mc6Var.b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int f() {
        return 2;
    }

    @Override
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override
    public final List getAnnotations() {
        return j54.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return j54.a;
        }
        zma.i(bh4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final oga i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                bqb.d("Unreached");
                return null;
            }
            return this.a;
        }
        zma.i(bh4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    @Override
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
