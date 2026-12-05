package defpackage;
public final class hc6 {
    public final Object a;
    public final String b;

    public hc6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hc6) {
                hc6 hc6Var = (hc6) obj;
                if (this.a == hc6Var.a && this.b.equals(hc6Var.b)) {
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
