package defpackage;
public final class m49 {
    public final int a;
    public final boolean b;

    public m49(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && m49.class == obj.getClass()) {
                m49 m49Var = (m49) obj;
                if (this.a == m49Var.a && this.b == m49Var.b) {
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
