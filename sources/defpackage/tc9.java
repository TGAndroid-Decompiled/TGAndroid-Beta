package defpackage;
public final class tc9 {
    public final int a;
    public final boolean b;

    public tc9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tc9.class == obj.getClass()) {
                tc9 tc9Var = (tc9) obj;
                if (this.a == tc9Var.a && this.b == tc9Var.b) {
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
