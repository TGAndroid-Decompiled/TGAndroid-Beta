package defpackage;
public final class s29 {
    public final int a;
    public final boolean b;

    public s29(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && s29.class == obj.getClass()) {
                s29 s29Var = (s29) obj;
                if (this.a == s29Var.a && this.b == s29Var.b) {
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
