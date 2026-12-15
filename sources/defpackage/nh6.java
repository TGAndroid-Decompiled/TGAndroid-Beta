package defpackage;

import j$.util.Objects;
public final class nh6 {
    public final long a;
    public final float b;
    public final long c;

    public nh6(mh6 mh6Var) {
        this.a = mh6Var.a;
        this.b = mh6Var.b;
        this.c = mh6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nh6)) {
            return false;
        }
        nh6 nh6Var = (nh6) obj;
        if (this.a == nh6Var.a && this.b == nh6Var.b && this.c == nh6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
