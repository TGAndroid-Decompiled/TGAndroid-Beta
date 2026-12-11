package defpackage;

import java.util.List;
public final class e27 {
    public final bu5 a;
    public final int b;
    public final long c;

    public e27(List list, int i, long j) {
        this.a = bu5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e27)) {
            return false;
        }
        e27 e27Var = (e27) obj;
        if (this.a.equals(e27Var.a) && this.b == e27Var.b && this.c == e27Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return z1f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
