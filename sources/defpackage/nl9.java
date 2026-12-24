package defpackage;
public final class nl9 {
    public static final nl9 c = new nl9(0, false);
    public final byte a;
    public final boolean b;

    public nl9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && nl9.class == obj.getClass()) {
                nl9 nl9Var = (nl9) obj;
                if (this.a == nl9Var.a && this.b == nl9Var.b) {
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
