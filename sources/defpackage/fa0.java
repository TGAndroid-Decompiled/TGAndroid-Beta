package defpackage;
public final class fa0 extends rm7 {
    public final qm7 a;
    public final pm7 b;

    public fa0(qm7 qm7Var, pm7 pm7Var) {
        this.a = qm7Var;
        this.b = pm7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rm7) {
            rm7 rm7Var = (rm7) obj;
            qm7 qm7Var = this.a;
            if (qm7Var != null ? qm7Var.equals(((fa0) rm7Var).a) : ((fa0) rm7Var).a == null) {
                pm7 pm7Var = this.b;
                fa0 fa0Var = (fa0) rm7Var;
                if (pm7Var != null ? pm7Var.equals(fa0Var.b) : fa0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        qm7 qm7Var = this.a;
        if (qm7Var == null) {
            hashCode = 0;
        } else {
            hashCode = qm7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        pm7 pm7Var = this.b;
        if (pm7Var != null) {
            i = pm7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
