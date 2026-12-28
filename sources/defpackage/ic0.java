package defpackage;
public final class ic0 {
    public final long a;
    public final vc0 b;
    public final tb0 c;

    public ic0(long j, vc0 vc0Var, tb0 tb0Var) {
        this.a = j;
        this.b = vc0Var;
        this.c = tb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ic0) {
                ic0 ic0Var = (ic0) obj;
                if (this.a == ic0Var.a && this.b.equals(ic0Var.b) && this.c.equals(ic0Var.c)) {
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
