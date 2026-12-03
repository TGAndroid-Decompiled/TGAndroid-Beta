package defpackage;
public final class s73 {
    public final t59 a;
    public final boolean b;

    public s73(t59 t59Var, boolean z) {
        this.a = t59Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s73) {
            s73 s73Var = (s73) obj;
            if (s73Var.a.equals(this.a) && s73Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
