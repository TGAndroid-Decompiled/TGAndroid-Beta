package defpackage;
public final class rb0 extends r94 {
    public final Integer a;

    public rb0(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r94)) {
            return false;
        }
        Integer num = this.a;
        rb0 rb0Var = (rb0) ((r94) obj);
        if (num == null) {
            if (rb0Var.a == null) {
                return true;
            }
            return false;
        }
        return num.equals(rb0Var.a);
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
