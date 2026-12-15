package defpackage;
public final class n83 {
    public final n99 a;
    public final boolean b;

    public n83(n99 n99Var, boolean z) {
        this.a = n99Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n83) {
            n83 n83Var = (n83) obj;
            if (n83Var.a.equals(this.a) && n83Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
