package defpackage;
public final class td9 {
    public final int a;
    public final boolean b;

    public td9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && td9.class == obj.getClass()) {
                td9 td9Var = (td9) obj;
                if (this.a == td9Var.a && this.b == td9Var.b) {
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
