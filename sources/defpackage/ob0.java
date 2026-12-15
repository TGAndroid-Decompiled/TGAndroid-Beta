package defpackage;
public final class ob0 extends ur7 {
    public final tr7 a;
    public final sr7 b;

    public ob0(tr7 tr7Var, sr7 sr7Var) {
        this.a = tr7Var;
        this.b = sr7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ur7) {
            ur7 ur7Var = (ur7) obj;
            tr7 tr7Var = this.a;
            if (tr7Var != null ? tr7Var.equals(((ob0) ur7Var).a) : ((ob0) ur7Var).a == null) {
                sr7 sr7Var = this.b;
                ob0 ob0Var = (ob0) ur7Var;
                if (sr7Var != null ? sr7Var.equals(ob0Var.b) : ob0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        tr7 tr7Var = this.a;
        if (tr7Var == null) {
            hashCode = 0;
        } else {
            hashCode = tr7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        sr7 sr7Var = this.b;
        if (sr7Var != null) {
            i = sr7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
