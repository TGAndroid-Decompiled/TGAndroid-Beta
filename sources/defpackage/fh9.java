package defpackage;
public final class fh9 {
    public static final fh9 c = new fh9(0, false);
    public final byte a;
    public final boolean b;

    public fh9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fh9.class == obj.getClass()) {
                fh9 fh9Var = (fh9) obj;
                if (this.a == fh9Var.a && this.b == fh9Var.b) {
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
