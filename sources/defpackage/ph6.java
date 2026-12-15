package defpackage;

import j$.util.Objects;
public final class ph6 {
    public final long a;
    public final float b;
    public final long c;

    public ph6(oh6 oh6Var) {
        this.a = oh6Var.a;
        this.b = oh6Var.b;
        this.c = oh6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ph6)) {
            return false;
        }
        ph6 ph6Var = (ph6) obj;
        if (this.a == ph6Var.a && this.b == ph6Var.b && this.c == ph6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
