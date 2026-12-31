package defpackage;

import java.util.List;
public final class m07 {
    public final vr5 a;
    public final int b;
    public final long c;

    public m07(List list, int i, long j) {
        this.a = vr5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m07)) {
            return false;
        }
        m07 m07Var = (m07) obj;
        if (this.a.equals(m07Var.a) && this.b == m07Var.b && this.c == m07Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return of4.h(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
