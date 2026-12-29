package defpackage;

import java.util.List;
public final class k47 {
    public final fv5 a;
    public final int b;
    public final long c;

    public k47(List list, int i, long j) {
        this.a = fv5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k47)) {
            return false;
        }
        k47 k47Var = (k47) obj;
        if (this.a.equals(k47Var.a) && this.b == k47Var.b && this.c == k47Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return yuh.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
