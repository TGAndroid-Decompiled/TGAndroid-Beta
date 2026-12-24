package defpackage;

import java.util.List;
public final class h47 {
    public final lv5 a;
    public final int b;
    public final long c;

    public h47(List list, int i, long j) {
        this.a = lv5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h47)) {
            return false;
        }
        h47 h47Var = (h47) obj;
        if (this.a.equals(h47Var.a) && this.b == h47Var.b && this.c == h47Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return l7f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
