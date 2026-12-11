package defpackage;
public final class cb0 extends ja4 {
    public final Integer a;

    public cb0(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ja4)) {
            return false;
        }
        Integer num = this.a;
        cb0 cb0Var = (cb0) ((ja4) obj);
        if (num == null) {
            if (cb0Var.a == null) {
                return true;
            }
            return false;
        }
        return num.equals(cb0Var.a);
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
