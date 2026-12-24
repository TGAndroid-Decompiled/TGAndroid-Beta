package defpackage;
public final class el6 {
    public final Object a;
    public final String b;

    public el6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof el6) {
                el6 el6Var = (el6) obj;
                if (this.a == el6Var.a && this.b.equals(el6Var.b)) {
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
