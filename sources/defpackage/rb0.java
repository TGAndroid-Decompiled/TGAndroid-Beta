package defpackage;
public final class rb0 {
    public final sb0 a;
    public final ub0 b;
    public final tb0 c;

    public rb0(sb0 sb0Var, ub0 ub0Var, tb0 tb0Var) {
        this.a = sb0Var;
        this.b = ub0Var;
        this.c = tb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof rb0) {
                rb0 rb0Var = (rb0) obj;
                if (this.a.equals(rb0Var.a) && this.b.equals(rb0Var.b) && this.c.equals(rb0Var.c)) {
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
