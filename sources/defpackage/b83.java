package defpackage;
public final class b83 {
    public final r89 a;
    public final boolean b;

    public b83(r89 r89Var, boolean z) {
        this.a = r89Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b83) {
            b83 b83Var = (b83) obj;
            if (b83Var.a.equals(this.a) && b83Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
