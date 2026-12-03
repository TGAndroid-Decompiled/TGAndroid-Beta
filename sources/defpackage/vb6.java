package defpackage;
public final class vb6 {
    public final Object a;
    public final String b;

    public vb6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof vb6) {
                vb6 vb6Var = (vb6) obj;
                if (this.a == vb6Var.a && this.b.equals(vb6Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (System.identityHashCode(this.a) * 31);
    }
}
