package defpackage;

import j$.util.Objects;
public final class ce6 {
    public final long a;
    public final float b;
    public final long c;

    public ce6(be6 be6Var) {
        this.a = be6Var.a;
        this.b = be6Var.b;
        this.c = be6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce6)) {
            return false;
        }
        ce6 ce6Var = (ce6) obj;
        if (this.a == ce6Var.a && this.b == ce6Var.b && this.c == ce6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
