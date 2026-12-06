package defpackage;
public final class ib0 extends aq7 {
    public final zp7 a;
    public final yp7 b;

    public ib0(zp7 zp7Var, yp7 yp7Var) {
        this.a = zp7Var;
        this.b = yp7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aq7) {
            aq7 aq7Var = (aq7) obj;
            zp7 zp7Var = this.a;
            if (zp7Var != null ? zp7Var.equals(((ib0) aq7Var).a) : ((ib0) aq7Var).a == null) {
                yp7 yp7Var = this.b;
                ib0 ib0Var = (ib0) aq7Var;
                if (yp7Var != null ? yp7Var.equals(ib0Var.b) : ib0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        zp7 zp7Var = this.a;
        if (zp7Var == null) {
            hashCode = 0;
        } else {
            hashCode = zp7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        yp7 yp7Var = this.b;
        if (yp7Var != null) {
            i = yp7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
