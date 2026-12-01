package defpackage;
public final class gf9 {
    public static final gf9 c = new gf9(0, false);
    public final byte a;
    public final boolean b;

    public gf9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gf9.class == obj.getClass()) {
                gf9 gf9Var = (gf9) obj;
                if (this.a == gf9Var.a && this.b == gf9Var.b) {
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
