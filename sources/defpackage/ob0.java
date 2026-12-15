package defpackage;
public final class ob0 extends vr7 {
    public final ur7 a;
    public final tr7 b;

    public ob0(ur7 ur7Var, tr7 tr7Var) {
        this.a = ur7Var;
        this.b = tr7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vr7) {
            vr7 vr7Var = (vr7) obj;
            ur7 ur7Var = this.a;
            if (ur7Var != null ? ur7Var.equals(((ob0) vr7Var).a) : ((ob0) vr7Var).a == null) {
                tr7 tr7Var = this.b;
                ob0 ob0Var = (ob0) vr7Var;
                if (tr7Var != null ? tr7Var.equals(ob0Var.b) : ob0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        ur7 ur7Var = this.a;
        if (ur7Var == null) {
            hashCode = 0;
        } else {
            hashCode = ur7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        tr7 tr7Var = this.b;
        if (tr7Var != null) {
            i = tr7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
