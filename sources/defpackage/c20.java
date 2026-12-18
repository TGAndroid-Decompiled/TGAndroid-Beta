package defpackage;
public final class c20 {
    public static final c20 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public c20(b20 b20Var) {
        this.a = b20Var.a;
        this.b = b20Var.b;
        this.c = b20Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && c20.class == obj.getClass()) {
                c20 c20Var = (c20) obj;
                if (this.a == c20Var.a && this.b == c20Var.b && this.c == c20Var.c) {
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
