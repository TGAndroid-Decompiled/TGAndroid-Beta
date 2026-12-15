package defpackage;
public final class pb0 {
    public final long a;
    public final cc0 b;
    public final ab0 c;

    public pb0(long j, cc0 cc0Var, ab0 ab0Var) {
        this.a = j;
        this.b = cc0Var;
        this.c = ab0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof pb0) {
                pb0 pb0Var = (pb0) obj;
                if (this.a == pb0Var.a && this.b.equals(pb0Var.b) && this.c.equals(pb0Var.c)) {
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
