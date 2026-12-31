package defpackage;

import java.util.List;
public final class ea6 implements hca {
    public final hca a;
    public final hca b;

    public ea6(hca hcaVar, hca hcaVar2) {
        hcaVar.getClass();
        hcaVar2.getClass();
        this.a = hcaVar;
        this.b = hcaVar2;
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
        Integer b = ggb.b(str);
        if (b != null) {
            return b.intValue();
        }
        qf6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final z8i e() {
        return pgb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ea6) {
                ea6 ea6Var = (ea6) obj;
                if (!lv5.a(this.a, ea6Var.a) || !lv5.a(this.b, ea6Var.b)) {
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
        return f44.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return f44.a;
        }
        qba.n(of4.q(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final hca i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                une.b("Unreached");
                return null;
            }
            return this.a;
        }
        qba.n(of4.q(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
