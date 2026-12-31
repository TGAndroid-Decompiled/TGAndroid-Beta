package defpackage;
public final class h20 {
    public static final h20 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public h20(g20 g20Var) {
        this.a = g20Var.a;
        this.b = g20Var.b;
        this.c = g20Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && h20.class == obj.getClass()) {
                h20 h20Var = (h20) obj;
                if (this.a == h20Var.a && this.b == h20Var.b && this.c == h20Var.c) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
