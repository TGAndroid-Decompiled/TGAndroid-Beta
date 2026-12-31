package defpackage;
public final class ea0 extends kz2 {
    public final String a;
    public final String b;

    public ea0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof kz2) {
                ea0 ea0Var = (ea0) ((kz2) obj);
                if (this.a.equals(ea0Var.a) && this.b.equals(ea0Var.b)) {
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
        return c50.k(sb, this.b, "}");
    }
}
