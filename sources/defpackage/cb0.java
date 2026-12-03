package defpackage;
public final class cb0 extends ip7 {
    public final hp7 a;
    public final gp7 b;

    public cb0(hp7 hp7Var, gp7 gp7Var) {
        this.a = hp7Var;
        this.b = gp7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ip7) {
            ip7 ip7Var = (ip7) obj;
            hp7 hp7Var = this.a;
            if (hp7Var != null ? hp7Var.equals(((cb0) ip7Var).a) : ((cb0) ip7Var).a == null) {
                gp7 gp7Var = this.b;
                cb0 cb0Var = (cb0) ip7Var;
                if (gp7Var != null ? gp7Var.equals(cb0Var.b) : cb0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        hp7 hp7Var = this.a;
        if (hp7Var == null) {
            hashCode = 0;
        } else {
            hashCode = hp7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        gp7 gp7Var = this.b;
        if (gp7Var != null) {
            i = gp7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
