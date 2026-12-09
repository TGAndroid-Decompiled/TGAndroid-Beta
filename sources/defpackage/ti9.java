package defpackage;
public final class ti9 {
    public static final ti9 c = new ti9(0, false);
    public final byte a;
    public final boolean b;

    public ti9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ti9.class == obj.getClass()) {
                ti9 ti9Var = (ti9) obj;
                if (this.a == ti9Var.a && this.b == ti9Var.b) {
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
