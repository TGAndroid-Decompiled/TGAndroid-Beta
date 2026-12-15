package defpackage;
public final class q90 extends t13 {
    public final String a;
    public final String b;

    public q90(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof t13) {
                q90 q90Var = (q90) ((t13) obj);
                if (this.a.equals(q90Var.a) && this.b.equals(q90Var.b)) {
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
        return o40.l(sb, this.b, "}");
    }
}
