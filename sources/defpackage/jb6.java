package defpackage;
public final class jb6 {
    public final Object a;
    public final String b;

    public jb6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jb6) {
                jb6 jb6Var = (jb6) obj;
                if (this.a == jb6Var.a && this.b.equals(jb6Var.b)) {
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
