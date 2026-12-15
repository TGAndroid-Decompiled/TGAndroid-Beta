package defpackage;
public final class j59 {
    public final int a;
    public final boolean b;

    public j59(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && j59.class == obj.getClass()) {
                j59 j59Var = (j59) obj;
                if (this.a == j59Var.a && this.b == j59Var.b) {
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
