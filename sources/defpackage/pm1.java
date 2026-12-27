package defpackage;
public final class pm1 {
    public static final om1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof pm1) {
            if (!this.a.equals(((pm1) obj).a)) {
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
        if (obj instanceof nm1) {
            return ((nm1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
