package defpackage;

import java.util.List;
public final class c37 {
    public final zu5 a;
    public final int b;
    public final long c;

    public c37(List list, int i, long j) {
        this.a = zu5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c37)) {
            return false;
        }
        c37 c37Var = (c37) obj;
        if (this.a.equals(c37Var.a) && this.b == c37Var.b && this.c == c37Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return f4f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
