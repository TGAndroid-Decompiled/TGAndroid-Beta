package defpackage;
public final class jb0 {
    public final long a;
    public final wb0 b;
    public final ua0 c;

    public jb0(long j, wb0 wb0Var, ua0 ua0Var) {
        this.a = j;
        this.b = wb0Var;
        this.c = ua0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof jb0) {
                jb0 jb0Var = (jb0) obj;
                if (this.a == jb0Var.a && this.b.equals(jb0Var.b) && this.c.equals(jb0Var.c)) {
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
