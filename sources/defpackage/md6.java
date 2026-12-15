package defpackage;

import java.util.List;
public final class md6 implements rha {
    public final rha a;
    public final rha b;

    public md6(rha rhaVar, rha rhaVar2) {
        rhaVar.getClass();
        rhaVar2.getClass();
        this.a = rhaVar;
        this.b = rhaVar2;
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
        Integer b = rnb.b(str);
        if (b != null) {
            return b.intValue();
        }
        ji6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final baf e() {
        return aob.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof md6) {
                md6 md6Var = (md6) obj;
                if (!gy5.a(this.a, md6Var.a) || !gy5.a(this.b, md6Var.b)) {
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
        return y54.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return y54.a;
        }
        mja.j(jo4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final rha i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                vrb.b("Unreached");
                return null;
            }
            return this.a;
        }
        mja.j(jo4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
