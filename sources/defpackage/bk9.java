package defpackage;

import java.io.Serializable;
public final class bk9 implements n09, Serializable {
    public static final int c = 0;
    public final ma3 a;
    public final ma3 b;

    static {
        new bk9(ka3.d, ka3.c);
    }

    public bk9(ma3 ma3Var, ma3 ma3Var2) {
        this.a = ma3Var;
        this.b = ma3Var2;
        if (ma3Var.compareTo(ma3Var2) <= 0 && ma3Var != ka3.c && ma3Var2 != ka3.d) {
            return;
        }
        StringBuilder sb = new StringBuilder(16);
        ma3Var.b(sb);
        sb.append("..");
        ma3Var2.c(sb);
        po6.j("Invalid range: ".concat(sb.toString()));
        throw null;
    }

    public static bk9 a(Long l, Long l2) {
        return new bk9(new ka3(l, (byte) 2), new ma3(l2));
    }

    @Override
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        if (this.a.e(comparable) && !this.b.e(comparable)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bk9) {
            bk9 bk9Var = (bk9) obj;
            if (this.a.equals(bk9Var.a) && this.b.equals(bk9Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.a.b(sb);
        sb.append("..");
        this.b.c(sb);
        return sb.toString();
    }
}
