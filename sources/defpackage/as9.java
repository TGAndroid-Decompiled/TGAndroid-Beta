package defpackage;
public final class as9 {
    public static final as9 c = new as9(0, false);
    public final byte a;
    public final boolean b;

    public as9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && as9.class == obj.getClass()) {
                as9 as9Var = (as9) obj;
                if (this.a == as9Var.a && this.b == as9Var.b) {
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
