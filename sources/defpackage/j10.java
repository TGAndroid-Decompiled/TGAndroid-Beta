package defpackage;
public final class j10 {
    public static final j10 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public j10(i10 i10Var) {
        this.a = i10Var.a;
        this.b = i10Var.b;
        this.c = i10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && j10.class == obj.getClass()) {
                j10 j10Var = (j10) obj;
                if (this.a == j10Var.a && this.b == j10Var.b && this.c == j10Var.c) {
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
