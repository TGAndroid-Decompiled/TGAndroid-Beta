package defpackage;

import java.io.Serializable;
public final class gj9 implements rz8, Serializable {
    public static final int c = 0;
    public final ta3 a;
    public final ta3 b;

    static {
        new gj9(ra3.d, ra3.c);
    }

    public gj9(ta3 ta3Var, ta3 ta3Var2) {
        this.a = ta3Var;
        this.b = ta3Var2;
        if (ta3Var.compareTo(ta3Var2) <= 0 && ta3Var != ra3.c && ta3Var2 != ra3.d) {
            return;
        }
        StringBuilder sb = new StringBuilder(16);
        ta3Var.b(sb);
        sb.append("..");
        ta3Var2.c(sb);
        to6.k("Invalid range: ".concat(sb.toString()));
        throw null;
    }

    public static gj9 a(Long l, Long l2) {
        return new gj9(new ra3(l, (byte) 2), new ta3(l2));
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
        if (obj instanceof gj9) {
            gj9 gj9Var = (gj9) obj;
            if (this.a.equals(gj9Var.a) && this.b.equals(gj9Var.b)) {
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
