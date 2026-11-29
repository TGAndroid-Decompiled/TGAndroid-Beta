package defpackage;
public final class h90 extends i03 {
    public final String a;
    public final String b;

    public h90(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof i03) {
                h90 h90Var = (h90) ((i03) obj);
                if (this.a.equals(h90Var.a) && this.b.equals(h90Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomAttribute{key=");
        sb.append(this.a);
        sb.append(", value=");
        return b10.k(sb, this.b, "}");
    }
}
