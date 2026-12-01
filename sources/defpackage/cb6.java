package defpackage;
public final class cb6 {
    public final Object a;
    public final String b;

    public cb6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cb6) {
                cb6 cb6Var = (cb6) obj;
                if (this.a == cb6Var.a && this.b.equals(cb6Var.b)) {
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
