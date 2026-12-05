package defpackage;
public final class db0 extends up7 {
    public final tp7 a;
    public final sp7 b;

    public db0(tp7 tp7Var, sp7 sp7Var) {
        this.a = tp7Var;
        this.b = sp7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof up7) {
            up7 up7Var = (up7) obj;
            tp7 tp7Var = this.a;
            if (tp7Var != null ? tp7Var.equals(((db0) up7Var).a) : ((db0) up7Var).a == null) {
                sp7 sp7Var = this.b;
                db0 db0Var = (db0) up7Var;
                if (sp7Var != null ? sp7Var.equals(db0Var.b) : db0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        tp7 tp7Var = this.a;
        if (tp7Var == null) {
            hashCode = 0;
        } else {
            hashCode = tp7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        sp7 sp7Var = this.b;
        if (sp7Var != null) {
            i = sp7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
