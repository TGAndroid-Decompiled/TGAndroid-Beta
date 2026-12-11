package defpackage;
public final class b49 {
    public final int a;
    public final boolean b;

    public b49(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b49.class == obj.getClass()) {
                b49 b49Var = (b49) obj;
                if (this.a == b49Var.a && this.b == b49Var.b) {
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
