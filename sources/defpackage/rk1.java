package defpackage;
public final class rk1 {
    public static final qk1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof rk1) {
            if (!this.a.equals(((rk1) obj).a)) {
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
        if (obj instanceof pk1) {
            return ((pk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
