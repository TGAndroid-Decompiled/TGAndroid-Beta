package defpackage;
public final class g59 {
    public final int a;
    public final boolean b;

    public g59(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && g59.class == obj.getClass()) {
                g59 g59Var = (g59) obj;
                if (this.a == g59Var.a && this.b == g59Var.b) {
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
