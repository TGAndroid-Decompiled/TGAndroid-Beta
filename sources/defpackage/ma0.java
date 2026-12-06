package defpackage;
public final class ma0 extends w13 {
    public final String a;
    public final String b;

    public ma0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w13) {
            ma0 ma0Var = (ma0) ((w13) obj);
            if (this.a.equals(ma0Var.a) && this.b.equals(ma0Var.b)) {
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
        return f10.k(sb, this.b, "}");
    }
}
