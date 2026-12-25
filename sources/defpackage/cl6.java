package defpackage;
public final class cl6 {
    public final Object a;
    public final String b;

    public cl6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cl6) {
                cl6 cl6Var = (cl6) obj;
                if (this.a == cl6Var.a && this.b.equals(cl6Var.b)) {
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
