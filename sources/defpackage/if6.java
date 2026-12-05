package defpackage;

import j$.util.Objects;
public final class if6 {
    public final long a;
    public final float b;
    public final long c;

    public if6(hf6 hf6Var) {
        this.a = hf6Var.a;
        this.b = hf6Var.b;
        this.c = hf6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if6)) {
            return false;
        }
        if6 if6Var = (if6) obj;
        if (this.a == if6Var.a && this.b == if6Var.b && this.c == if6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
