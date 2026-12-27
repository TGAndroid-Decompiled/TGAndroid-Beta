package defpackage;

import java.util.List;
public final class tj6 implements xqa {
    public final xqa a;
    public final xqa b;

    public tj6(xqa xqaVar, xqa xqaVar2) {
        xqaVar.getClass();
        xqaVar2.getClass();
        this.a = xqaVar;
        this.b = xqaVar2;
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
        Integer b = dxb.b(str);
        if (b != null) {
            return b.intValue();
        }
        po6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final q6h e() {
        return mxb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tj6) {
                tj6 tj6Var = (tj6) obj;
                if (!i46.a(this.a, tj6Var.a) || !i46.a(this.b, tj6Var.b)) {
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
        return s94.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return s94.a;
        }
        oga.p(kl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final xqa i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                dld.b("Unreached");
                return null;
            }
            return this.a;
        }
        oga.p(kl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
