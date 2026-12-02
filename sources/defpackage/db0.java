package defpackage;
public final class db0 {
    public final long a;
    public final qb0 b;
    public final oa0 c;

    public db0(long j, qb0 qb0Var, oa0 oa0Var) {
        this.a = j;
        this.b = qb0Var;
        this.c = oa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof db0) {
                db0 db0Var = (db0) obj;
                if (this.a == db0Var.a && this.b.equals(db0Var.b) && this.c.equals(db0Var.c)) {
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
