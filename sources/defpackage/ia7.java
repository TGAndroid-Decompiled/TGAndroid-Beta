package defpackage;

import java.util.List;
public final class ia7 {
    public final b16 a;
    public final int b;
    public final long c;

    public ia7(List list, int i, long j) {
        this.a = b16.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia7)) {
            return false;
        }
        ia7 ia7Var = (ia7) obj;
        if (this.a.equals(ia7Var.a) && this.b == ia7Var.b && this.c == ia7Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ghf.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
