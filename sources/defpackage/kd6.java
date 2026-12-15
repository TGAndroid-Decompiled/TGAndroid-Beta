package defpackage;

import java.util.List;
public final class kd6 implements pha {
    public final pha a;
    public final pha b;

    public kd6(pha phaVar, pha phaVar2) {
        phaVar.getClass();
        phaVar2.getClass();
        this.a = phaVar;
        this.b = phaVar2;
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
        Integer b = pnb.b(str);
        if (b != null) {
            return b.intValue();
        }
        hi6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final z9f e() {
        return ynb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kd6) {
                kd6 kd6Var = (kd6) obj;
                if (!ey5.a(this.a, kd6Var.a) || !ey5.a(this.b, kd6Var.b)) {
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
        return y54.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return y54.a;
        }
        kja.j(jo4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final pha i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                trb.b("Unreached");
                return null;
            }
            return this.a;
        }
        kja.j(jo4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
