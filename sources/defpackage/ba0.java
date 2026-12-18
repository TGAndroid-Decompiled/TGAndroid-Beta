package defpackage;
public final class ba0 extends y23 {
    public final String a;
    public final String b;

    public ba0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof y23) {
                ba0 ba0Var = (ba0) ((y23) obj);
                if (this.a.equals(ba0Var.a) && this.b.equals(ba0Var.b)) {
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
        return y40.k(sb, this.b, "}");
    }
}
