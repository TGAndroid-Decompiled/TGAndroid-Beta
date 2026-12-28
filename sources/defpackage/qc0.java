package defpackage;
public final class qc0 {
    public final rc0 a;
    public final tc0 b;
    public final sc0 c;

    public qc0(rc0 rc0Var, tc0 tc0Var, sc0 sc0Var) {
        this.a = rc0Var;
        this.b = tc0Var;
        this.c = sc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof qc0) {
                qc0 qc0Var = (qc0) obj;
                if (this.a.equals(qc0Var.a) && this.b.equals(qc0Var.b) && this.c.equals(qc0Var.c)) {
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
