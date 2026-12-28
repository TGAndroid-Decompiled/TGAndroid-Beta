package defpackage;
public final class te6 {
    public final Object a;
    public final String b;

    public te6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof te6) {
                te6 te6Var = (te6) obj;
                if (this.a == te6Var.a && this.b.equals(te6Var.b)) {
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
