package defpackage;
public final class lb0 extends r13 {
    public final String a;
    public final String b;

    public lb0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r13) {
            lb0 lb0Var = (lb0) ((r13) obj);
            if (this.a.equals(lb0Var.a) && this.b.equals(lb0Var.b)) {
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
        return h50.k(sb, this.b, "}");
    }
}
