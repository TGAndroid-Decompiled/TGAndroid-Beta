package defpackage;
public final class t10 {
    public static final t10 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public t10(s10 s10Var) {
        this.a = s10Var.a;
        this.b = s10Var.b;
        this.c = s10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && t10.class == obj.getClass()) {
                t10 t10Var = (t10) obj;
                if (this.a == t10Var.a && this.b == t10Var.b && this.c == t10Var.c) {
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
