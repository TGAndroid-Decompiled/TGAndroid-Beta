package defpackage;
public final class qh9 {
    public static final qh9 c = new qh9(0, false);
    public final byte a;
    public final boolean b;

    public qh9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qh9.class == obj.getClass()) {
                qh9 qh9Var = (qh9) obj;
                if (this.a == qh9Var.a && this.b == qh9Var.b) {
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
