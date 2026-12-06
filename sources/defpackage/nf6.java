package defpackage;

import j$.util.Objects;
public final class nf6 {
    public final long a;
    public final float b;
    public final long c;

    public nf6(mf6 mf6Var) {
        this.a = mf6Var.a;
        this.b = mf6Var.b;
        this.c = mf6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf6)) {
            return false;
        }
        nf6 nf6Var = (nf6) obj;
        if (this.a == nf6Var.a && this.b == nf6Var.b && this.c == nf6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
