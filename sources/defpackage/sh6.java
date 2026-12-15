package defpackage;

import j$.util.Objects;
public final class sh6 {
    public final long a;
    public final float b;
    public final long c;

    public sh6(rh6 rh6Var) {
        this.a = rh6Var.a;
        this.b = rh6Var.b;
        this.c = rh6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh6)) {
            return false;
        }
        sh6 sh6Var = (sh6) obj;
        if (this.a == sh6Var.a && this.b == sh6Var.b && this.c == sh6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
