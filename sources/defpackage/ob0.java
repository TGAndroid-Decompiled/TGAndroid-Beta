package defpackage;
public final class ob0 {
    public final pb0 a;
    public final rb0 b;
    public final qb0 c;

    public ob0(pb0 pb0Var, rb0 rb0Var, qb0 qb0Var) {
        this.a = pb0Var;
        this.b = rb0Var;
        this.c = qb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ob0) {
                ob0 ob0Var = (ob0) obj;
                if (this.a.equals(ob0Var.a) && this.b.equals(ob0Var.b) && this.c.equals(ob0Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.b + ", deviceData=" + this.c + "}";
    }
}
