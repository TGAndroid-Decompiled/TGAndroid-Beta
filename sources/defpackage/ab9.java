package defpackage;

import java.io.Serializable;
public final class ab9 implements cs8, Serializable {
    public static final int c = 0;
    public final q73 a;
    public final q73 b;

    static {
        new ab9(o73.d, o73.c);
    }

    public ab9(q73 q73Var, q73 q73Var2) {
        this.a = q73Var;
        this.b = q73Var2;
        if (q73Var.compareTo(q73Var2) <= 0 && q73Var != o73.c && q73Var2 != o73.d) {
            return;
        }
        StringBuilder sb = new StringBuilder(16);
        q73Var.b(sb);
        sb.append("..");
        q73Var2.c(sb);
        ji6.l("Invalid range: ".concat(sb.toString()));
        throw null;
    }

    public static ab9 a(Long l, Long l2) {
        return new ab9(new o73(l, (byte) 2), new q73(l2));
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
        if (obj instanceof ab9) {
            ab9 ab9Var = (ab9) obj;
            if (this.a.equals(ab9Var.a) && this.b.equals(ab9Var.b)) {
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
