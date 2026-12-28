package defpackage;
public final class m20 {
    public static final m20 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public m20(l20 l20Var) {
        this.a = l20Var.a;
        this.b = l20Var.b;
        this.c = l20Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && m20.class == obj.getClass()) {
                m20 m20Var = (m20) obj;
                if (this.a == m20Var.a && this.b == m20Var.b && this.c == m20Var.c) {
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
