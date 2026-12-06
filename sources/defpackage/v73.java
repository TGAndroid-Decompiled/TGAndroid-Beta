package defpackage;
public final class v73 {
    public final l79 a;
    public final boolean b;

    public v73(l79 l79Var, boolean z) {
        this.a = l79Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v73) {
            v73 v73Var = (v73) obj;
            if (v73Var.a.equals(this.a) && v73Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
