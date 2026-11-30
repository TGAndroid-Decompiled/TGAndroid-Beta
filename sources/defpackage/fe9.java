package defpackage;
public final class fe9 {
    public static final fe9 c = new fe9(0, false);
    public final byte a;
    public final boolean b;

    public fe9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fe9.class == obj.getClass()) {
                fe9 fe9Var = (fe9) obj;
                if (this.a == fe9Var.a && this.b == fe9Var.b) {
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
