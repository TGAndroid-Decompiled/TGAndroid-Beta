package defpackage;

import java.io.Serializable;
public final class gk9 implements q09, Serializable {
    public static final int c = 0;
    public final va3 a;
    public final va3 b;

    static {
        new gk9(ta3.d, ta3.c);
    }

    public gk9(va3 va3Var, va3 va3Var2) {
        this.a = va3Var;
        this.b = va3Var2;
        if (va3Var.compareTo(va3Var2) <= 0 && va3Var != ta3.c && va3Var2 != ta3.d) {
            return;
        }
        StringBuilder sb = new StringBuilder(16);
        va3Var.b(sb);
        sb.append("..");
        va3Var2.c(sb);
        wo6.j("Invalid range: ".concat(sb.toString()));
        throw null;
    }

    public static gk9 a(Long l, Long l2) {
        return new gk9(new ta3(l, (byte) 2), new va3(l2));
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
        if (obj instanceof gk9) {
            gk9 gk9Var = (gk9) obj;
            if (this.a.equals(gk9Var.a) && this.b.equals(gk9Var.b)) {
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
