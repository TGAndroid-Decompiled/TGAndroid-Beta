package defpackage;

import j$.util.Objects;
public final class fd6 {
    public final long a;
    public final float b;
    public final long c;

    public fd6(ed6 ed6Var) {
        this.a = ed6Var.a;
        this.b = ed6Var.b;
        this.c = ed6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fd6)) {
            return false;
        }
        fd6 fd6Var = (fd6) obj;
        if (this.a == fd6Var.a && this.b == fd6Var.b && this.c == fd6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
