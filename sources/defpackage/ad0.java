package defpackage;
public final class ad0 {
    public final long a;
    public final nd0 b;
    public final lc0 c;

    public ad0(long j, nd0 nd0Var, lc0 lc0Var) {
        this.a = j;
        this.b = nd0Var;
        this.c = lc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ad0) {
                ad0 ad0Var = (ad0) obj;
                if (this.a == ad0Var.a && this.b.equals(ad0Var.b) && this.c.equals(ad0Var.c)) {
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
