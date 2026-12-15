package defpackage;

import java.util.List;
public final class e37 {
    public final bv5 a;
    public final int b;
    public final long c;

    public e37(List list, int i, long j) {
        this.a = bv5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e37)) {
            return false;
        }
        e37 e37Var = (e37) obj;
        if (this.a.equals(e37Var.a) && this.b == e37Var.b && this.c == e37Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return h4f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
