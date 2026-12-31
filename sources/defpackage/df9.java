package defpackage;
public final class df9 {
    public static final df9 c = new df9(0, false);
    public final byte a;
    public final boolean b;

    public df9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && df9.class == obj.getClass()) {
                df9 df9Var = (df9) obj;
                if (this.a == df9Var.a && this.b == df9Var.b) {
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
