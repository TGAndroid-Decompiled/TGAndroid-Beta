package defpackage;
public final class k90 extends e13 {
    public final String a;
    public final String b;

    public k90(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof e13) {
                k90 k90Var = (k90) ((e13) obj);
                if (this.a.equals(k90Var.a) && this.b.equals(k90Var.b)) {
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
        return f10.k(sb, this.b, "}");
    }
}
