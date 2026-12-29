package defpackage;

import java.io.Serializable;
public final class tc9 implements ut8, Serializable {
    public static final int c = 0;
    public final r73 a;
    public final r73 b;

    static {
        new tc9(p73.d, p73.c);
    }

    public tc9(r73 r73Var, r73 r73Var2) {
        this.a = r73Var;
        this.b = r73Var2;
        if (r73Var.compareTo(r73Var2) <= 0 && r73Var != p73.c && r73Var2 != p73.d) {
            return;
        }
        StringBuilder sb = new StringBuilder(16);
        r73Var.b(sb);
        sb.append("..");
        r73Var2.c(sb);
        ej6.j("Invalid range: ".concat(sb.toString()));
        throw null;
    }

    public static tc9 a(Long l, Long l2) {
        return new tc9(new p73(l, (byte) 2), new r73(l2));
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
        if (obj instanceof tc9) {
            tc9 tc9Var = (tc9) obj;
            if (this.a.equals(tc9Var.a) && this.b.equals(tc9Var.b)) {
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
