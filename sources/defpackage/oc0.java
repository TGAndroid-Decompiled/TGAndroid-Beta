package defpackage;
public final class oc0 extends mf4 {
    public final Integer a;

    public oc0(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mf4)) {
            return false;
        }
        Integer num = this.a;
        oc0 oc0Var = (oc0) ((mf4) obj);
        if (num == null) {
            if (oc0Var.a == null) {
                return true;
            }
            return false;
        }
        return num.equals(oc0Var.a);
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
