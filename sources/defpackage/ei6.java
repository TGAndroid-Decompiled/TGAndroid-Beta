package defpackage;

import j$.util.Objects;
public final class ei6 {
    public final long a;
    public final float b;
    public final long c;

    public ei6(di6 di6Var) {
        this.a = di6Var.a;
        this.b = di6Var.b;
        this.c = di6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei6)) {
            return false;
        }
        ei6 ei6Var = (ei6) obj;
        if (this.a == ei6Var.a && this.b == ei6Var.b && this.c == ei6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
