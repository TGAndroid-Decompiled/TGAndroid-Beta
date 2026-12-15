package defpackage;
public final class pe6 {
    public final Object a;
    public final String b;

    public pe6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof pe6) {
                pe6 pe6Var = (pe6) obj;
                if (this.a == pe6Var.a && this.b.equals(pe6Var.b)) {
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
