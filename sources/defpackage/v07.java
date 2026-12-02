package defpackage;

import java.util.List;
public final class v07 {
    public final js5 a;
    public final int b;
    public final long c;

    public v07(List list, int i, long j) {
        this.a = js5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v07)) {
            return false;
        }
        v07 v07Var = (v07) obj;
        if (this.a.equals(v07Var.a) && this.b == v07Var.b && this.c == v07Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return rze.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
