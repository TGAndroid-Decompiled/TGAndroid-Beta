package defpackage;

import j$.util.Objects;
public final class ie6 {
    public final long a;
    public final float b;
    public final long c;

    public ie6(he6 he6Var) {
        this.a = he6Var.a;
        this.b = he6Var.b;
        this.c = he6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ie6)) {
            return false;
        }
        ie6 ie6Var = (ie6) obj;
        if (this.a == ie6Var.a && this.b == ie6Var.b && this.c == ie6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
