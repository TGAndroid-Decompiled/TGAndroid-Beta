package defpackage;

import java.util.List;
public final class r86 implements hba {
    public final hba a;
    public final hba b;

    public r86(hba hbaVar, hba hbaVar2) {
        hbaVar.getClass();
        hbaVar2.getClass();
        this.a = hbaVar;
        this.b = hbaVar2;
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
        Integer b = lgb.b(str);
        if (b != null) {
            return b.intValue();
        }
        no5.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final y1f e() {
        return ugb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r86) {
                r86 r86Var = (r86) obj;
                if (!pt5.a(this.a, r86Var.a) || !pt5.a(this.b, r86Var.b)) {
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
        return c44.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return c44.a;
        }
        vpa.c(te4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final hba i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                okb.g("Unreached");
                return null;
            }
            return this.a;
        }
        vpa.c(te4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
