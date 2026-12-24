package defpackage;
public final class gs9 {
    public static final gs9 c = new gs9(0, false);
    public final byte a;
    public final boolean b;

    public gs9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gs9.class == obj.getClass()) {
                gs9 gs9Var = (gs9) obj;
                if (this.a == gs9Var.a && this.b == gs9Var.b) {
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
