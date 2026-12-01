package defpackage;
public final class pa0 extends to7 {
    public final so7 a;
    public final ro7 b;

    public pa0(so7 so7Var, ro7 ro7Var) {
        this.a = so7Var;
        this.b = ro7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof to7) {
            to7 to7Var = (to7) obj;
            so7 so7Var = this.a;
            if (so7Var != null ? so7Var.equals(((pa0) to7Var).a) : ((pa0) to7Var).a == null) {
                ro7 ro7Var = this.b;
                pa0 pa0Var = (pa0) to7Var;
                if (ro7Var != null ? ro7Var.equals(pa0Var.b) : pa0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        so7 so7Var = this.a;
        if (so7Var == null) {
            hashCode = 0;
        } else {
            hashCode = so7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        ro7 ro7Var = this.b;
        if (ro7Var != null) {
            i = ro7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
