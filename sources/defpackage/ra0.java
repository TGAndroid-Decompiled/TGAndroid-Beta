package defpackage;
public final class ra0 extends b23 {
    public final String a;
    public final String b;

    public ra0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b23) {
            ra0 ra0Var = (ra0) ((b23) obj);
            if (this.a.equals(ra0Var.a) && this.b.equals(ra0Var.b)) {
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
        return k10.k(sb, this.b, "}");
    }
}
