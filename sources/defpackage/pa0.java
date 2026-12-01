package defpackage;
public final class pa0 extends so7 {
    public final ro7 a;
    public final qo7 b;

    public pa0(ro7 ro7Var, qo7 qo7Var) {
        this.a = ro7Var;
        this.b = qo7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof so7) {
            so7 so7Var = (so7) obj;
            ro7 ro7Var = this.a;
            if (ro7Var != null ? ro7Var.equals(((pa0) so7Var).a) : ((pa0) so7Var).a == null) {
                qo7 qo7Var = this.b;
                pa0 pa0Var = (pa0) so7Var;
                if (qo7Var != null ? qo7Var.equals(pa0Var.b) : pa0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        ro7 ro7Var = this.a;
        if (ro7Var == null) {
            hashCode = 0;
        } else {
            hashCode = ro7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        qo7 qo7Var = this.b;
        if (qo7Var != null) {
            i = qo7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
