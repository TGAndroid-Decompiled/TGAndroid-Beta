package defpackage;

import java.util.List;
public final class ra6 implements bea {
    public final bea a;
    public final bea b;

    public ra6(bea beaVar, bea beaVar2) {
        beaVar.getClass();
        beaVar2.getClass();
        this.a = beaVar;
        this.b = beaVar2;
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
        Integer b = hjb.b(str);
        if (b != null) {
            return b.intValue();
        }
        of6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final i5f e() {
        return qjb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ra6) {
                ra6 ra6Var = (ra6) obj;
                if (!pv5.a(this.a, ra6Var.a) || !pv5.a(this.b, ra6Var.b)) {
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
        return a54.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return a54.a;
        }
        cqa.h(jg4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final bea i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                knb.g("Unreached");
                return null;
            }
            return this.a;
        }
        cqa.h(jg4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
