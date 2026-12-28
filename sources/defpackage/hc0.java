package defpackage;
public final class hc0 extends cs7 {
    public final bs7 a;
    public final as7 b;

    public hc0(bs7 bs7Var, as7 as7Var) {
        this.a = bs7Var;
        this.b = as7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cs7) {
            cs7 cs7Var = (cs7) obj;
            bs7 bs7Var = this.a;
            if (bs7Var != null ? bs7Var.equals(((hc0) cs7Var).a) : ((hc0) cs7Var).a == null) {
                as7 as7Var = this.b;
                hc0 hc0Var = (hc0) cs7Var;
                if (as7Var != null ? as7Var.equals(hc0Var.b) : hc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        bs7 bs7Var = this.a;
        if (bs7Var == null) {
            hashCode = 0;
        } else {
            hashCode = bs7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        as7 as7Var = this.b;
        if (as7Var != null) {
            i = as7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
