package defpackage;

import java.util.List;
public final class qa6 implements aea {
    public final aea a;
    public final aea b;

    public qa6(aea aeaVar, aea aeaVar2) {
        aeaVar.getClass();
        aeaVar2.getClass();
        this.a = aeaVar;
        this.b = aeaVar2;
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
        Integer b = gjb.b(str);
        if (b != null) {
            return b.intValue();
        }
        nf6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final h5f e() {
        return pjb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qa6) {
                qa6 qa6Var = (qa6) obj;
                if (!ov5.a(this.a, qa6Var.a) || !ov5.a(this.b, qa6Var.b)) {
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
        bqa.h(ig4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final aea i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                jnb.g("Unreached");
                return null;
            }
            return this.a;
        }
        bqa.h(ig4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
