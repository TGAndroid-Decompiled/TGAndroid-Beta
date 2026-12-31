package defpackage;
public final class d19 {
    public final int a;
    public final boolean b;

    public d19(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && d19.class == obj.getClass()) {
                d19 d19Var = (d19) obj;
                if (this.a == d19Var.a && this.b == d19Var.b) {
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
