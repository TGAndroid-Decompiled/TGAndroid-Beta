package defpackage;

import java.util.List;
public final class dz6 {
    public final sq5 a;
    public final int b;
    public final long c;

    public dz6(List list, int i, long j) {
        this.a = sq5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz6)) {
            return false;
        }
        dz6 dz6Var = (dz6) obj;
        if (this.a.equals(dz6Var.a) && this.b == dz6Var.b && this.c == dz6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return pxe.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
