package defpackage;
public final class h59 {
    public final int a;
    public final boolean b;

    public h59(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && h59.class == obj.getClass()) {
                h59 h59Var = (h59) obj;
                if (this.a == h59Var.a && this.b == h59Var.b) {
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
