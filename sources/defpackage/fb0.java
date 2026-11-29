package defpackage;
public final class fb0 extends mn7 {
    public final ln7 a;
    public final kn7 b;

    public fb0(ln7 ln7Var, kn7 kn7Var) {
        this.a = ln7Var;
        this.b = kn7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mn7) {
            mn7 mn7Var = (mn7) obj;
            ln7 ln7Var = this.a;
            if (ln7Var != null ? ln7Var.equals(((fb0) mn7Var).a) : ((fb0) mn7Var).a == null) {
                kn7 kn7Var = this.b;
                fb0 fb0Var = (fb0) mn7Var;
                if (kn7Var != null ? kn7Var.equals(fb0Var.b) : fb0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        ln7 ln7Var = this.a;
        if (ln7Var == null) {
            hashCode = 0;
        } else {
            hashCode = ln7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        kn7 kn7Var = this.b;
        if (kn7Var != null) {
            i = kn7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
