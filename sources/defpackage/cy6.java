package defpackage;

import java.util.List;
public final class cy6 {
    public final op5 a;
    public final int b;
    public final long c;

    public cy6(List list, int i, long j) {
        this.a = op5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cy6)) {
            return false;
        }
        cy6 cy6Var = (cy6) obj;
        if (this.a.equals(cy6Var.a) && this.b == cy6Var.b && this.c == cy6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return qve.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
