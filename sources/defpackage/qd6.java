package defpackage;
public final class qd6 {
    public final Object a;
    public final String b;

    public qd6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qd6) {
                qd6 qd6Var = (qd6) obj;
                if (this.a == qd6Var.a && this.b.equals(qd6Var.b)) {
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
