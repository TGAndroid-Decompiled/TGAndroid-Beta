package defpackage;
public final class me6 {
    public final Object a;
    public final String b;

    public me6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof me6) {
                me6 me6Var = (me6) obj;
                if (this.a == me6Var.a && this.b.equals(me6Var.b)) {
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
