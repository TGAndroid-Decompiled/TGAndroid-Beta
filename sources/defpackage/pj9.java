package defpackage;
public final class pj9 {
    public static final pj9 c = new pj9(0, false);
    public final byte a;
    public final boolean b;

    public pj9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pj9.class == obj.getClass()) {
                pj9 pj9Var = (pj9) obj;
                if (this.a == pj9Var.a && this.b == pj9Var.b) {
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
