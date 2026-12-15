package defpackage;
public final class db0 extends ab4 {
    public final Integer a;

    public db0(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ab4)) {
            return false;
        }
        Integer num = this.a;
        db0 db0Var = (db0) ((ab4) obj);
        if (num == null) {
            if (db0Var.a == null) {
                return true;
            }
            return false;
        }
        return num.equals(db0Var.a);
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
