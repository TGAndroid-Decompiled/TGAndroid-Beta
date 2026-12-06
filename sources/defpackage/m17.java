package defpackage;

import java.util.List;
public final class m17 {
    public final ys5 a;
    public final int b;
    public final long c;

    public m17(List list, int i, long j) {
        this.a = ys5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m17)) {
            return false;
        }
        m17 m17Var = (m17) obj;
        if (this.a.equals(m17Var.a) && this.b == m17Var.b && this.c == m17Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return l1f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
