package defpackage;
public final class t09 {
    public final int a;
    public final boolean b;

    public t09(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && t09.class == obj.getClass()) {
                t09 t09Var = (t09) obj;
                if (this.a == t09Var.a && this.b == t09Var.b) {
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
