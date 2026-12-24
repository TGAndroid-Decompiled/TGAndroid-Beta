package defpackage;

import j$.util.Objects;
public final class fo6 {
    public final long a;
    public final float b;
    public final long c;

    public fo6(eo6 eo6Var) {
        this.a = eo6Var.a;
        this.b = eo6Var.b;
        this.c = eo6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fo6)) {
            return false;
        }
        fo6 fo6Var = (fo6) obj;
        if (this.a == fo6Var.a && this.b == fo6Var.b && this.c == fo6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
