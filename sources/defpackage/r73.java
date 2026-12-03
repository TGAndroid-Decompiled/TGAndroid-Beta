package defpackage;
public final class r73 {
    public final s59 a;
    public final boolean b;

    public r73(s59 s59Var, boolean z) {
        this.a = s59Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r73) {
            r73 r73Var = (r73) obj;
            if (r73Var.a.equals(this.a) && r73Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
