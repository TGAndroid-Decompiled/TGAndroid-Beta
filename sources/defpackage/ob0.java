package defpackage;
public final class ob0 extends xr7 {
    public final wr7 a;
    public final vr7 b;

    public ob0(wr7 wr7Var, vr7 vr7Var) {
        this.a = wr7Var;
        this.b = vr7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xr7) {
            xr7 xr7Var = (xr7) obj;
            wr7 wr7Var = this.a;
            if (wr7Var != null ? wr7Var.equals(((ob0) xr7Var).a) : ((ob0) xr7Var).a == null) {
                vr7 vr7Var = this.b;
                ob0 ob0Var = (ob0) xr7Var;
                if (vr7Var != null ? vr7Var.equals(ob0Var.b) : ob0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        wr7 wr7Var = this.a;
        if (wr7Var == null) {
            hashCode = 0;
        } else {
            hashCode = wr7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        vr7 vr7Var = this.b;
        if (vr7Var != null) {
            i = vr7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
