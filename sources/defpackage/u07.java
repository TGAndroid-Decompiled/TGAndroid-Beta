package defpackage;

import java.util.List;
public final class u07 {
    public final is5 a;
    public final int b;
    public final long c;

    public u07(List list, int i, long j) {
        this.a = is5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u07)) {
            return false;
        }
        u07 u07Var = (u07) obj;
        if (this.a.equals(u07Var.a) && this.b == u07Var.b && this.c == u07Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return qze.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
