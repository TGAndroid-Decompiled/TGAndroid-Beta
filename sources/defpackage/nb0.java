package defpackage;
public final class nb0 extends ir7 {
    public final hr7 a;
    public final gr7 b;

    public nb0(hr7 hr7Var, gr7 gr7Var) {
        this.a = hr7Var;
        this.b = gr7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ir7) {
            ir7 ir7Var = (ir7) obj;
            hr7 hr7Var = this.a;
            if (hr7Var != null ? hr7Var.equals(((nb0) ir7Var).a) : ((nb0) ir7Var).a == null) {
                gr7 gr7Var = this.b;
                nb0 nb0Var = (nb0) ir7Var;
                if (gr7Var != null ? gr7Var.equals(nb0Var.b) : nb0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        hr7 hr7Var = this.a;
        if (hr7Var == null) {
            hashCode = 0;
        } else {
            hashCode = hr7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        gr7 gr7Var = this.b;
        if (gr7Var != null) {
            i = gr7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
