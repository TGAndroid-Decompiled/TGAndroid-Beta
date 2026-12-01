package defpackage;
public final class qa0 {
    public final long a;
    public final db0 b;
    public final ba0 c;

    public qa0(long j, db0 db0Var, ba0 ba0Var) {
        this.a = j;
        this.b = db0Var;
        this.c = ba0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof qa0) {
                qa0 qa0Var = (qa0) obj;
                if (this.a == qa0Var.a && this.b.equals(qa0Var.b) && this.c.equals(qa0Var.c)) {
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
