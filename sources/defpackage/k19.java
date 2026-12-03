package defpackage;
public final class k19 {
    public final int a;
    public final boolean b;

    public k19(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && k19.class == obj.getClass()) {
                k19 k19Var = (k19) obj;
                if (this.a == k19Var.a && this.b == k19Var.b) {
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
