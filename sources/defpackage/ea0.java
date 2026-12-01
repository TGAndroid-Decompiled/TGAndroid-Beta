package defpackage;
public final class ea0 extends i94 {
    public final Integer a;

    public ea0(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i94)) {
            return false;
        }
        Integer num = this.a;
        ea0 ea0Var = (ea0) ((i94) obj);
        if (num == null) {
            if (ea0Var.a == null) {
                return true;
            }
            return false;
        }
        return num.equals(ea0Var.a);
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return 1000003 ^ hashCode;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.a + "}";
    }
}
