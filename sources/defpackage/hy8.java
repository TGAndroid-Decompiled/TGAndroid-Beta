package defpackage;
public final class hy8 {
    public final int a;
    public final boolean b;

    public hy8(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hy8.class == obj.getClass()) {
                hy8 hy8Var = (hy8) obj;
                if (this.a == hy8Var.a && this.b == hy8Var.b) {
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
