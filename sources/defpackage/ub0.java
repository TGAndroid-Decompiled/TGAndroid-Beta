package defpackage;

import java.util.List;
public final class ub0 extends n43 {
    public final String a;
    public final int b;
    public final List c;

    public ub0(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n43) {
            ub0 ub0Var = (ub0) ((n43) obj);
            if (this.a.equals(ub0Var.a) && this.b == ub0Var.b && this.c.equals(ub0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.b + ", frames=" + this.c + "}";
    }
}
