package defpackage;
public final class v00 {
    public static final v00 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public v00(u00 u00Var) {
        this.a = u00Var.a;
        this.b = u00Var.b;
        this.c = u00Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && v00.class == obj.getClass()) {
                v00 v00Var = (v00) obj;
                if (this.a == v00Var.a && this.b == v00Var.b && this.c == v00Var.c) {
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
