package defpackage;
public final class gb0 {
    public final long a;
    public final tb0 b;
    public final ra0 c;

    public gb0(long j, tb0 tb0Var, ra0 ra0Var) {
        this.a = j;
        this.b = tb0Var;
        this.c = ra0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof gb0) {
                gb0 gb0Var = (gb0) obj;
                if (this.a == gb0Var.a && this.b.equals(gb0Var.b) && this.c.equals(gb0Var.c)) {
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
