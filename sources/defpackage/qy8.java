package defpackage;
public final class qy8 {
    public final int a;
    public final boolean b;

    public qy8(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qy8.class == obj.getClass()) {
                qy8 qy8Var = (qy8) obj;
                if (this.a == qy8Var.a && this.b == qy8Var.b) {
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
