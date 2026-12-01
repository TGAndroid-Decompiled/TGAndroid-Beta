package defpackage;
public final class u09 {
    public final int a;
    public final boolean b;

    public u09(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && u09.class == obj.getClass()) {
                u09 u09Var = (u09) obj;
                if (this.a == u09Var.a && this.b == u09Var.b) {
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
