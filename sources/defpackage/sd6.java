package defpackage;

import java.util.List;
public final class sd6 implements oia {
    public final oia a;
    public final oia b;

    public sd6(oia oiaVar, oia oiaVar2) {
        oiaVar.getClass();
        oiaVar2.getClass();
        this.a = oiaVar;
        this.b = oiaVar2;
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
        ej6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final y0i e() {
        return ynb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sd6) {
                sd6 sd6Var = (sd6) obj;
                if (!vy5.a(this.a, sd6Var.a) || !vy5.a(this.b, sd6Var.b)) {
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
        return d64.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return d64.a;
        }
        xha.n(sh4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final oia i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                rfe.b("Unreached");
                return null;
            }
            return this.a;
        }
        xha.n(sh4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
