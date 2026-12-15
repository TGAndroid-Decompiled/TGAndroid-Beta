package defpackage;

import java.util.List;
public final class hd6 implements lha {
    public final lha a;
    public final lha b;

    public hd6(lha lhaVar, lha lhaVar2) {
        lhaVar.getClass();
        lhaVar2.getClass();
        this.a = lhaVar;
        this.b = lhaVar2;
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
        Integer b = fnb.b(str);
        if (b != null) {
            return b.intValue();
        }
        ei6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final n9f e() {
        return onb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hd6) {
                hd6 hd6Var = (hd6) obj;
                if (!by5.a(this.a, hd6Var.a) || !by5.a(this.b, hd6Var.b)) {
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
        return v54.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return v54.a;
        }
        gja.j(go4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final lha i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                irb.b("Unreached");
                return null;
            }
            return this.a;
        }
        gja.j(go4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
