package defpackage;
public final class bb0 extends z33 {
    public final String a;
    public final String b;

    public bb0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof z33) {
                bb0 bb0Var = (bb0) ((z33) obj);
                if (this.a.equals(bb0Var.a) && this.b.equals(bb0Var.b)) {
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
        return y50.k(sb, this.b, "}");
    }
}
