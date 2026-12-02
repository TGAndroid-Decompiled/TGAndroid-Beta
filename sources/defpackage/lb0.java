package defpackage;
public final class lb0 {
    public final mb0 a;
    public final ob0 b;
    public final nb0 c;

    public lb0(mb0 mb0Var, ob0 ob0Var, nb0 nb0Var) {
        this.a = mb0Var;
        this.b = ob0Var;
        this.c = nb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof lb0) {
                lb0 lb0Var = (lb0) obj;
                if (this.a.equals(lb0Var.a) && this.b.equals(lb0Var.b) && this.c.equals(lb0Var.c)) {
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
