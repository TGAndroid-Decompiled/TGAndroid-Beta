package defpackage;

import java.util.List;
public final class qi6 implements opa {
    public final opa a;
    public final opa b;

    public qi6(opa opaVar, opa opaVar2) {
        opaVar.getClass();
        opaVar2.getClass();
        this.a = opaVar;
        this.b = opaVar2;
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
        Integer b = jvb.b(str);
        if (b != null) {
            return b.intValue();
        }
        nn6.k(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final skf e() {
        return svb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qi6) {
                qi6 qi6Var = (qi6) obj;
                if (!j36.a(this.a, qi6Var.a) || !j36.a(this.b, qi6Var.b)) {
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
        return r84.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return r84.a;
        }
        ffa.l(nk4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final opa i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                wzb.b("Unreached");
                return null;
            }
            return this.a;
        }
        ffa.l(nk4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
