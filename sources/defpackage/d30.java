package defpackage;
public final class d30 {
    public static final d30 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public d30(c30 c30Var) {
        this.a = c30Var.a;
        this.b = c30Var.b;
        this.c = c30Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && d30.class == obj.getClass()) {
                d30 d30Var = (d30) obj;
                if (this.a == d30Var.a && this.b == d30Var.b && this.c == d30Var.c) {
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
