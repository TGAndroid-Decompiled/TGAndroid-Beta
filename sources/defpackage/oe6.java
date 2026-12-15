package defpackage;
public final class oe6 {
    public final Object a;
    public final String b;

    public oe6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof oe6) {
                oe6 oe6Var = (oe6) obj;
                if (this.a == oe6Var.a && this.b.equals(oe6Var.b)) {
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
