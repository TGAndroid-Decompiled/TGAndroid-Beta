package defpackage;
public final class l19 {
    public final int a;
    public final boolean b;

    public l19(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && l19.class == obj.getClass()) {
                l19 l19Var = (l19) obj;
                if (this.a == l19Var.a && this.b == l19Var.b) {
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
