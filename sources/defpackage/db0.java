package defpackage;
public final class db0 extends q33 {
    public final String a;
    public final String b;

    public db0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q33) {
            db0 db0Var = (db0) ((q33) obj);
            if (this.a.equals(db0Var.a) && this.b.equals(db0Var.b)) {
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
        return y40.k(sb, this.b, "}");
    }
}
