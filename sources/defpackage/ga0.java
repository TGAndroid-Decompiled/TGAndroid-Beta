package defpackage;
public final class ga0 extends r13 {
    public final String a;
    public final String b;

    public ga0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r13) {
            ga0 ga0Var = (ga0) ((r13) obj);
            if (this.a.equals(ga0Var.a) && this.b.equals(ga0Var.b)) {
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
        return z00.k(sb, this.b, "}");
    }
}
