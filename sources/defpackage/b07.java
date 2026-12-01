package defpackage;

import java.util.List;
public final class b07 {
    public final or5 a;
    public final int b;
    public final long c;

    public b07(List list, int i, long j) {
        this.a = or5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b07)) {
            return false;
        }
        b07 b07Var = (b07) obj;
        if (this.a.equals(b07Var.a) && this.b == b07Var.b && this.c == b07Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return tye.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
