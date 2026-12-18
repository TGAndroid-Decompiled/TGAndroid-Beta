package defpackage;

import java.io.Serializable;
public final class mi9 implements dz8, Serializable {
    public static final int c = 0;
    public final r93 a;
    public final r93 b;

    static {
        new mi9(p93.d, p93.c);
    }

    public mi9(r93 r93Var, r93 r93Var2) {
        this.a = r93Var;
        this.b = r93Var2;
        if (r93Var.compareTo(r93Var2) <= 0 && r93Var != p93.c && r93Var2 != p93.d) {
            return;
        }
        StringBuilder sb = new StringBuilder(16);
        r93Var.b(sb);
        sb.append("..");
        r93Var2.c(sb);
        nn6.k("Invalid range: ".concat(sb.toString()));
        throw null;
    }

    public static mi9 a(Long l, Long l2) {
        return new mi9(new p93(l, (byte) 2), new r93(l2));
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
        if (obj instanceof mi9) {
            mi9 mi9Var = (mi9) obj;
            if (this.a.equals(mi9Var.a) && this.b.equals(mi9Var.b)) {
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
