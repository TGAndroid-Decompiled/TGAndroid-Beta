package defpackage;

import java.util.List;
public final class od6 implements uga {
    public final uga a;
    public final uga b;

    public od6(uga ugaVar, uga ugaVar2) {
        ugaVar.getClass();
        ugaVar2.getClass();
        this.a = ugaVar;
        this.b = ugaVar2;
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
        Integer b = plb.b(str);
        if (b != null) {
            return b.intValue();
        }
        ji6.l(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final gxh e() {
        return ylb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof od6) {
                od6 od6Var = (od6) obj;
                if (!uy5.a(this.a, od6Var.a) || !uy5.a(this.b, od6Var.b)) {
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
        return c64.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return c64.a;
        }
        t6a.o(rh4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final uga i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                vce.b("Unreached");
                return null;
            }
            return this.a;
        }
        t6a.o(rh4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
