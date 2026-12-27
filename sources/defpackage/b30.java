package defpackage;
public final class b30 {
    public static final b30 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public b30(a30 a30Var) {
        this.a = a30Var.a;
        this.b = a30Var.b;
        this.c = a30Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b30.class == obj.getClass()) {
                b30 b30Var = (b30) obj;
                if (this.a == b30Var.a && this.b == b30Var.b && this.c == b30Var.c) {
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
