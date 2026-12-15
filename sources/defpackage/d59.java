package defpackage;
public final class d59 {
    public final int a;
    public final boolean b;

    public d59(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && d59.class == obj.getClass()) {
                d59 d59Var = (d59) obj;
                if (this.a == d59Var.a && this.b == d59Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.a * 31) + (this.b ? 1 : 0);
    }
}
