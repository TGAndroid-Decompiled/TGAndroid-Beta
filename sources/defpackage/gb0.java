package defpackage;
public final class gb0 extends c03 {
    public final String a;
    public final String b;

    public gb0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c03) {
            gb0 gb0Var = (gb0) ((c03) obj);
            if (this.a.equals(gb0Var.a) && this.b.equals(gb0Var.b)) {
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
        return c50.k(sb, this.b, "}");
    }
}
