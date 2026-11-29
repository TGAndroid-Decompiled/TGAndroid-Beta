package defpackage;
public final class pk1 {
    public static final ok1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof pk1) {
            if (!this.a.equals(((pk1) obj).a)) {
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
        if (obj instanceof nk1) {
            return ((nk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
