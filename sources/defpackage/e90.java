package defpackage;
public final class e90 extends z03 {
    public final String a;
    public final String b;

    public e90(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof z03) {
                e90 e90Var = (e90) ((z03) obj);
                if (this.a.equals(e90Var.a) && this.b.equals(e90Var.b)) {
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
        return z00.k(sb, this.b, "}");
    }
}
