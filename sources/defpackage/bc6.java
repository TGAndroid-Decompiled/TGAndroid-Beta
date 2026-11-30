package defpackage;

import j$.util.Objects;
public final class bc6 {
    public final long a;
    public final float b;
    public final long c;

    public bc6(ac6 ac6Var) {
        this.a = ac6Var.a;
        this.b = ac6Var.b;
        this.c = ac6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bc6)) {
            return false;
        }
        bc6 bc6Var = (bc6) obj;
        if (this.a == bc6Var.a && this.b == bc6Var.b && this.c == bc6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
