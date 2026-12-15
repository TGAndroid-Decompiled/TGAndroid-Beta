package defpackage;
public final class sj9 {
    public static final sj9 c = new sj9(0, false);
    public final byte a;
    public final boolean b;

    public sj9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sj9.class == obj.getClass()) {
                sj9 sj9Var = (sj9) obj;
                if (this.a == sj9Var.a && this.b == sj9Var.b) {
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
