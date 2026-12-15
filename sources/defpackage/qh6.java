package defpackage;

import j$.util.Objects;
public final class qh6 {
    public final long a;
    public final float b;
    public final long c;

    public qh6(ph6 ph6Var) {
        this.a = ph6Var.a;
        this.b = ph6Var.b;
        this.c = ph6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh6)) {
            return false;
        }
        qh6 qh6Var = (qh6) obj;
        if (this.a == qh6Var.a && this.b == qh6Var.b && this.c == qh6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
