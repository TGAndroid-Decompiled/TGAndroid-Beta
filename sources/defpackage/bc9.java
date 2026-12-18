package defpackage;
public final class bc9 {
    public final int a;
    public final boolean b;

    public bc9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bc9.class == obj.getClass()) {
                bc9 bc9Var = (bc9) obj;
                if (this.a == bc9Var.a && this.b == bc9Var.b) {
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
