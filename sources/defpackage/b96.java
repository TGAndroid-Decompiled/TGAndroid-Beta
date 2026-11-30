package defpackage;
public final class b96 {
    public final Object a;
    public final String b;

    public b96(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b96) {
                b96 b96Var = (b96) obj;
                if (this.a == b96Var.a && this.b.equals(b96Var.b)) {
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
