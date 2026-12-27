package defpackage;

import java.util.List;
public final class aa7 {
    public final t06 a;
    public final int b;
    public final long c;

    public aa7(List list, int i, long j) {
        this.a = t06.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa7)) {
            return false;
        }
        aa7 aa7Var = (aa7) obj;
        if (this.a.equals(aa7Var.a) && this.b == aa7Var.b && this.c == aa7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return q0h.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
