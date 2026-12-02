package defpackage;
public final class i10 {
    public static final i10 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public i10(h10 h10Var) {
        this.a = h10Var.a;
        this.b = h10Var.b;
        this.c = h10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i10.class == obj.getClass()) {
                i10 i10Var = (i10) obj;
                if (this.a == i10Var.a && this.b == i10Var.b && this.c == i10Var.c) {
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
