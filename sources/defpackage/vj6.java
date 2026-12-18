package defpackage;
public final class vj6 {
    public final Object a;
    public final String b;

    public vj6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof vj6) {
                vj6 vj6Var = (vj6) obj;
                if (this.a == vj6Var.a && this.b.equals(vj6Var.b)) {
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
