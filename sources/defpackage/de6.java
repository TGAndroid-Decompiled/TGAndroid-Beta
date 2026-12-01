package defpackage;

import j$.util.Objects;
public final class de6 {
    public final long a;
    public final float b;
    public final long c;

    public de6(ce6 ce6Var) {
        this.a = ce6Var.a;
        this.b = ce6Var.b;
        this.c = ce6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof de6)) {
            return false;
        }
        de6 de6Var = (de6) obj;
        if (this.a == de6Var.a && this.b == de6Var.b && this.c == de6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
