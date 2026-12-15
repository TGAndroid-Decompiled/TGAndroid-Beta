package defpackage;

import java.util.List;
public final class jd6 implements oha {
    public final oha a;
    public final oha b;

    public jd6(oha ohaVar, oha ohaVar2) {
        ohaVar.getClass();
        ohaVar2.getClass();
        this.a = ohaVar;
        this.b = ohaVar2;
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
        Integer b = mnb.b(str);
        if (b != null) {
            return b.intValue();
        }
        gi6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final x9f e() {
        return vnb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jd6) {
                jd6 jd6Var = (jd6) obj;
                if (!dy5.a(this.a, jd6Var.a) || !dy5.a(this.b, jd6Var.b)) {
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
        return x54.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return x54.a;
        }
        jja.j(io4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final oha i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                prb.b("Unreached");
                return null;
            }
            return this.a;
        }
        jja.j(io4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
