package defpackage;
public final class ua0 extends f94 {
    public final Integer a;

    public ua0(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f94)) {
            return false;
        }
        Integer num = this.a;
        ua0 ua0Var = (ua0) ((f94) obj);
        if (num == null) {
            if (ua0Var.a == null) {
                return true;
            }
            return false;
        }
        return num.equals(ua0Var.a);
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
