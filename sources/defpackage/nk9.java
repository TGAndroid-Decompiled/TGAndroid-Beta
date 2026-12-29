package defpackage;
public final class nk9 {
    public static final nk9 c = new nk9(0, false);
    public final byte a;
    public final boolean b;

    public nk9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && nk9.class == obj.getClass()) {
                nk9 nk9Var = (nk9) obj;
                if (this.a == nk9Var.a && this.b == nk9Var.b) {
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
