package defpackage;
public final class ea6 {
    public final Object a;
    public final String b;

    public ea6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ea6) {
                ea6 ea6Var = (ea6) obj;
                if (this.a == ea6Var.a && this.b.equals(ea6Var.b)) {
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
