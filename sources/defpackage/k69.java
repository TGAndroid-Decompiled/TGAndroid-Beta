package defpackage;
public final class k69 {
    public final int a;
    public final boolean b;

    public k69(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && k69.class == obj.getClass()) {
                k69 k69Var = (k69) obj;
                if (this.a == k69Var.a && this.b == k69Var.b) {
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
