package defpackage;
public final class qz8 {
    public final int a;
    public final boolean b;

    public qz8(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qz8.class == obj.getClass()) {
                qz8 qz8Var = (qz8) obj;
                if (this.a == qz8Var.a && this.b == qz8Var.b) {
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
