package defpackage;
public final class ic0 {
    public final jc0 a;
    public final lc0 b;
    public final kc0 c;

    public ic0(jc0 jc0Var, lc0 lc0Var, kc0 kc0Var) {
        this.a = jc0Var;
        this.b = lc0Var;
        this.c = kc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ic0) {
                ic0 ic0Var = (ic0) obj;
                if (this.a.equals(ic0Var.a) && this.b.equals(ic0Var.b) && this.c.equals(ic0Var.c)) {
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
