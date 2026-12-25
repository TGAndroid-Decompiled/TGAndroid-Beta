package defpackage;
public final class dc0 extends r43 {
    public final String a;
    public final String b;

    public dc0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r43) {
            dc0 dc0Var = (dc0) ((r43) obj);
            if (this.a.equals(dc0Var.a) && this.b.equals(dc0Var.b)) {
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
        return y50.k(sb, this.b, "}");
    }
}
