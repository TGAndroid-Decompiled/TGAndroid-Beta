package defpackage;
public final class ob0 {
    public final long a;
    public final bc0 b;
    public final za0 c;

    public ob0(long j, bc0 bc0Var, za0 za0Var) {
        this.a = j;
        this.b = bc0Var;
        this.c = za0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ob0) {
                ob0 ob0Var = (ob0) obj;
                if (this.a == ob0Var.a && this.b.equals(ob0Var.b) && this.c.equals(ob0Var.c)) {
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
