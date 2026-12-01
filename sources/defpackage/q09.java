package defpackage;
public final class q09 {
    public final int a;
    public final boolean b;

    public q09(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && q09.class == obj.getClass()) {
                q09 q09Var = (q09) obj;
                if (this.a == q09Var.a && this.b == q09Var.b) {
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
