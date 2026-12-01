package defpackage;
public final class t90 extends y03 {
    public final String a;
    public final String b;

    public t90(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y03) {
            t90 t90Var = (t90) ((y03) obj);
            if (this.a.equals(t90Var.a) && this.b.equals(t90Var.b)) {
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
        return m00.k(sb, this.b, "}");
    }
}
