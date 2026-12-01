package defpackage;
public final class r80 extends g03 {
    public final String a;
    public final String b;

    public r80(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof g03) {
                r80 r80Var = (r80) ((g03) obj);
                if (this.a.equals(r80Var.a) && this.b.equals(r80Var.b)) {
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
        return m00.k(sb, this.b, "}");
    }
}
