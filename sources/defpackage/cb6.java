package defpackage;

import java.util.List;
public final class cb6 implements ifa {
    public final ifa a;
    public final ifa b;

    public cb6(ifa ifaVar, ifa ifaVar2) {
        ifaVar.getClass();
        ifaVar2.getClass();
        this.a = ifaVar;
        this.b = ifaVar2;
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
        Integer b = ukb.b(str);
        if (b != null) {
            return b.intValue();
        }
        zf6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final c7f e() {
        return dlb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cb6) {
                cb6 cb6Var = (cb6) obj;
                if (!yv5.a(this.a, cb6Var.a) || !yv5.a(this.b, cb6Var.b)) {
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
        return b54.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return b54.a;
        }
        rla.j(tg4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final ifa i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                xob.c("Unreached");
                return null;
            }
            return this.a;
        }
        rla.j(tg4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
