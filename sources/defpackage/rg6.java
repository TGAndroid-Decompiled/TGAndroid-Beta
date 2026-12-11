package defpackage;

import j$.util.Objects;
public final class rg6 {
    public final long a;
    public final float b;
    public final long c;

    public rg6(qg6 qg6Var) {
        this.a = qg6Var.a;
        this.b = qg6Var.b;
        this.c = qg6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rg6)) {
            return false;
        }
        rg6 rg6Var = (rg6) obj;
        if (this.a == rg6Var.a && this.b == rg6Var.b && this.c == rg6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
