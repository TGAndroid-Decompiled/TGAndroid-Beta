package defpackage;
public final class rj1 {
    public static final qj1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof rj1) {
            if (!this.a.equals(((rj1) obj).a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof pj1) {
            return ((pj1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
