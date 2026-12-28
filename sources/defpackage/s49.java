package defpackage;
public final class s49 {
    public final int a;
    public final boolean b;

    public s49(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && s49.class == obj.getClass()) {
                s49 s49Var = (s49) obj;
                if (this.a == s49Var.a && this.b == s49Var.b) {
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
