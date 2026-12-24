package defpackage;
public final class df6 {
    public final Object a;
    public final String b;

    public df6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof df6) {
                df6 df6Var = (df6) obj;
                if (this.a == df6Var.a && this.b.equals(df6Var.b)) {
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
