package defpackage;
public final class gr9 {
    public static final gr9 c = new gr9(0, false);
    public final byte a;
    public final boolean b;

    public gr9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gr9.class == obj.getClass()) {
                gr9 gr9Var = (gr9) obj;
                if (this.a == gr9Var.a && this.b == gr9Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.a << 1) + (this.b ? 1 : 0);
    }
}
