package defpackage;
public final class ob0 extends rr7 {
    public final qr7 a;
    public final pr7 b;

    public ob0(qr7 qr7Var, pr7 pr7Var) {
        this.a = qr7Var;
        this.b = pr7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rr7) {
            rr7 rr7Var = (rr7) obj;
            qr7 qr7Var = this.a;
            if (qr7Var != null ? qr7Var.equals(((ob0) rr7Var).a) : ((ob0) rr7Var).a == null) {
                pr7 pr7Var = this.b;
                ob0 ob0Var = (ob0) rr7Var;
                if (pr7Var != null ? pr7Var.equals(ob0Var.b) : ob0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        qr7 qr7Var = this.a;
        if (qr7Var == null) {
            hashCode = 0;
        } else {
            hashCode = qr7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        pr7 pr7Var = this.b;
        if (pr7Var != null) {
            i = pr7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
