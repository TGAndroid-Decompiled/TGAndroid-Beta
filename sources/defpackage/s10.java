package defpackage;
public final class s10 {
    public static final s10 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public s10(r10 r10Var) {
        this.a = r10Var.a;
        this.b = r10Var.b;
        this.c = r10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && s10.class == obj.getClass()) {
                s10 s10Var = (s10) obj;
                if (this.a == s10Var.a && this.b == s10Var.b && this.c == s10Var.c) {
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
