package defpackage;
public final class sa0 extends j23 {
    public final String a;
    public final String b;

    public sa0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j23) {
            sa0 sa0Var = (sa0) ((j23) obj);
            if (this.a.equals(sa0Var.a) && this.b.equals(sa0Var.b)) {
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
        return o40.l(sb, this.b, "}");
    }
}
