package defpackage;
public final class bc0 extends l43 {
    public final String a;
    public final String b;

    public bc0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l43) {
            bc0 bc0Var = (bc0) ((l43) obj);
            if (this.a.equals(bc0Var.a) && this.b.equals(bc0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutVariant{rolloutId=");
        sb.append(this.a);
        sb.append(", variantId=");
        return w50.k(sb, this.b, "}");
    }
}
