package defpackage;
public final class mk1 {
    public static final lk1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof mk1) {
            if (!this.a.equals(((mk1) obj).a)) {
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
        if (obj instanceof kk1) {
            return ((kk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
