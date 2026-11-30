package defpackage;
public final class fa0 extends tn7 {
    public final sn7 a;
    public final rn7 b;

    public fa0(sn7 sn7Var, rn7 rn7Var) {
        this.a = sn7Var;
        this.b = rn7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tn7) {
            tn7 tn7Var = (tn7) obj;
            sn7 sn7Var = this.a;
            if (sn7Var != null ? sn7Var.equals(((fa0) tn7Var).a) : ((fa0) tn7Var).a == null) {
                rn7 rn7Var = this.b;
                fa0 fa0Var = (fa0) tn7Var;
                if (rn7Var != null ? rn7Var.equals(fa0Var.b) : fa0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        sn7 sn7Var = this.a;
        if (sn7Var == null) {
            hashCode = 0;
        } else {
            hashCode = sn7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        rn7 rn7Var = this.b;
        if (rn7Var != null) {
            i = rn7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
