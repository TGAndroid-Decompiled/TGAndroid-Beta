package defpackage;
public final class cc0 extends bp7 {
    public final ap7 a;
    public final zo7 b;

    public cc0(ap7 ap7Var, zo7 zo7Var) {
        this.a = ap7Var;
        this.b = zo7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bp7) {
            bp7 bp7Var = (bp7) obj;
            ap7 ap7Var = this.a;
            if (ap7Var != null ? ap7Var.equals(((cc0) bp7Var).a) : ((cc0) bp7Var).a == null) {
                zo7 zo7Var = this.b;
                cc0 cc0Var = (cc0) bp7Var;
                if (zo7Var != null ? zo7Var.equals(cc0Var.b) : cc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        ap7 ap7Var = this.a;
        if (ap7Var == null) {
            hashCode = 0;
        } else {
            hashCode = ap7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        zo7 zo7Var = this.b;
        if (zo7Var != null) {
            i = zo7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
