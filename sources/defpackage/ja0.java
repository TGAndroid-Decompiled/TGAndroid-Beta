package defpackage;
public final class ja0 extends z03 {
    public final String a;
    public final String b;

    public ja0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof z03) {
                ja0 ja0Var = (ja0) ((z03) obj);
                if (this.a.equals(ja0Var.a) && this.b.equals(ja0Var.b)) {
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
        return h50.k(sb, this.b, "}");
    }
}
