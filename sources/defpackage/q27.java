package defpackage;

import java.util.List;
public final class q27 {
    public final cu5 a;
    public final int b;
    public final long c;

    public q27(List list, int i, long j) {
        this.a = cu5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q27)) {
            return false;
        }
        q27 q27Var = (q27) obj;
        if (this.a.equals(q27Var.a) && this.b == q27Var.b && this.c == q27Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return i2f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
