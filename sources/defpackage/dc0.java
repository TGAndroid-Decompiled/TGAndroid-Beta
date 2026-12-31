package defpackage;
public final class dc0 {
    public final long a;
    public final qc0 b;
    public final ob0 c;

    public dc0(long j, qc0 qc0Var, ob0 ob0Var) {
        this.a = j;
        this.b = qc0Var;
        this.c = ob0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof dc0) {
                dc0 dc0Var = (dc0) obj;
                if (this.a == dc0Var.a && this.b.equals(dc0Var.b) && this.c.equals(dc0Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
