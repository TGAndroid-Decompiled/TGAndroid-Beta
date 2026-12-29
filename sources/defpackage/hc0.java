package defpackage;
public final class hc0 extends ht7 {
    public final gt7 a;
    public final ft7 b;

    public hc0(gt7 gt7Var, ft7 ft7Var) {
        this.a = gt7Var;
        this.b = ft7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ht7) {
            ht7 ht7Var = (ht7) obj;
            gt7 gt7Var = this.a;
            if (gt7Var != null ? gt7Var.equals(((hc0) ht7Var).a) : ((hc0) ht7Var).a == null) {
                ft7 ft7Var = this.b;
                hc0 hc0Var = (hc0) ht7Var;
                if (ft7Var != null ? ft7Var.equals(hc0Var.b) : hc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        gt7 gt7Var = this.a;
        if (gt7Var == null) {
            hashCode = 0;
        } else {
            hashCode = gt7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        ft7 ft7Var = this.b;
        if (ft7Var != null) {
            i = ft7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
