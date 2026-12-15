package defpackage;
public final class re6 {
    public final Object a;
    public final String b;

    public re6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof re6) {
                re6 re6Var = (re6) obj;
                if (this.a == re6Var.a && this.b.equals(re6Var.b)) {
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
