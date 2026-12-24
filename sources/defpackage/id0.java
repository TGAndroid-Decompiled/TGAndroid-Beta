package defpackage;
public final class id0 {
    public final jd0 a;
    public final ld0 b;
    public final kd0 c;

    public id0(jd0 jd0Var, ld0 ld0Var, kd0 kd0Var) {
        this.a = jd0Var;
        this.b = ld0Var;
        this.c = kd0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof id0) {
                id0 id0Var = (id0) obj;
                if (this.a.equals(id0Var.a) && this.b.equals(id0Var.b) && this.c.equals(id0Var.c)) {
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
