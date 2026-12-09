package defpackage;

import j$.util.Objects;
public final class sg6 {
    public final long a;
    public final float b;
    public final long c;

    public sg6(rg6 rg6Var) {
        this.a = rg6Var.a;
        this.b = rg6Var.b;
        this.c = rg6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sg6)) {
            return false;
        }
        sg6 sg6Var = (sg6) obj;
        if (this.a == sg6Var.a && this.b == sg6Var.b && this.c == sg6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
