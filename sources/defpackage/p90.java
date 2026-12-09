package defpackage;
public final class p90 extends j13 {
    public final String a;
    public final String b;

    public p90(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof j13) {
                p90 p90Var = (p90) ((j13) obj);
                if (this.a.equals(p90Var.a) && this.b.equals(p90Var.b)) {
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
        return k10.k(sb, this.b, "}");
    }
}
