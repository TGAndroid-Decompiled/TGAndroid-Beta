package defpackage;
public final class b39 {
    public final int a;
    public final boolean b;

    public b39(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b39.class == obj.getClass()) {
                b39 b39Var = (b39) obj;
                if (this.a == b39Var.a && this.b == b39Var.b) {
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
