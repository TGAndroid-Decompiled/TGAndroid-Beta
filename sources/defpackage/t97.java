package defpackage;

import java.util.List;
public final class t97 {
    public final x06 a;
    public final int b;
    public final long c;

    public t97(List list, int i, long j) {
        this.a = x06.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t97)) {
            return false;
        }
        t97 t97Var = (t97) obj;
        if (this.a.equals(t97Var.a) && this.b == t97Var.b && this.c == t97Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return bgf.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
