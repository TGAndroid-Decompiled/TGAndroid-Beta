package defpackage;
public final class ac0 {
    public final long a;
    public final nc0 b;
    public final lb0 c;

    public ac0(long j, nc0 nc0Var, lb0 lb0Var) {
        this.a = j;
        this.b = nc0Var;
        this.c = lb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ac0) {
                ac0 ac0Var = (ac0) obj;
                if (this.a == ac0Var.a && this.b.equals(ac0Var.b) && this.c.equals(ac0Var.c)) {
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
